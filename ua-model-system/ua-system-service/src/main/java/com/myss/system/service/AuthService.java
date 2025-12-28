package com.myss.system.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.myss.commons.model.vo.LoginVo;
import com.myss.commons.model.vo.R;
import com.myss.component.config.Uuid7Generator;
import com.myss.system.domain.LoginDto;
import com.myss.system.domain.SysRole;
import com.myss.system.domain.SysUser;
import com.myss.system.domain.SysUserRole;
import com.myss.system.repository.SysRoleRepository;
import com.myss.system.repository.SysUserRepository;
import com.myss.system.repository.SysUserRoleRepository;
import com.myss.web.domain.bo.CustomUserDetails;
import com.myss.web.service.impl.UserDetailsCacheService;
import com.myss.web.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthService {

    /**
     * 系统用户仓库
     */
    private final SysUserRepository sysUserRepository;

    /**
     * 系统用户角色仓库
     */
    private final SysUserRoleRepository sysUserRoleRepository;

    /**
     * 系统角色仓库
     */
    private final SysRoleRepository sysRoleRepository;

    /**
     * UUID7 生成器
     */
    private final Uuid7Generator uuid7Generator;

    /**
     * 缓存用户详情服务
     */
    private final UserDetailsCacheService userDetailsCacheService;

    /**
     * JWT util
     */
    private final JwtUtil jwtUtil;

    /**
     * 密码编码器
     */
    private final PasswordEncoder passwordEncoder;

    public R<LoginVo> login(LoginDto dto) {

        final String username = dto.username();

        final String password = dto.password();

        // 1. 校验用户名非空
        if (StringUtils.isBlank(username)) {
            throw new UsernameNotFoundException("用户名不能为空");
        }

        if (StringUtils.isBlank(password)) {
            throw new UsernameNotFoundException("密码不能为空");
        }

        //  查询用户
        SysUser sysUser = sysUserRepository.getOne(
                new LambdaQueryWrapper<SysUser>().eq(SysUser::getUsername, username));
        if (sysUser == null) {
            throw new UsernameNotFoundException("用户不存在：" + username);
        }

        //  手动校验密码（若不用 AuthenticationManager）
        else if (!passwordEncoder.matches(password, sysUser.getPassword())) {
            throw new BadCredentialsException("账户或密码错误");
        }

        // 查询用户角色
        final List<SysUserRole> list = sysUserRoleRepository.list(
                new LambdaQueryWrapper<SysUserRole>().eq(SysUserRole::getUserId, sysUser.getId()));

        // 汇总角色 id 集合
        final Set<Long> roleIds = list.stream()
                .map(SysUserRole::getRoleId)
                .collect(Collectors.toSet());

        // 查询用户角色关联关系
        List<SysRole> roles = sysRoleRepository.list(
                new LambdaQueryWrapper<SysRole>().in(SysRole::getId, roleIds)
        );

        // 汇总角色名称集合
        final Set<String> roleNames = roles.stream()
                .map(SysRole::getRoleCode)
                // 转为大写
                .map(String::toUpperCase)
                .collect(Collectors.toSet());

        //  封装为自定义用户详情
        final CustomUserDetails customUserDetails = new CustomUserDetails(
                sysUser.getId(), uuid7Generator.uuid7(), sysUser.getUsername(), sysUser.getPassword(), roleNames,
                sysUser.getEnabled()
        );

        final Boolean b = userDetailsCacheService.setUserCache(customUserDetails);
        if (Boolean.TRUE.equals(b)) {
            String token = jwtUtil.generateToken(customUserDetails);
            // 3. 返回 Token
            final LoginVo loginVo = new LoginVo();
            loginVo.setAccessToken(token);
            loginVo.setExpire(jwtUtil.extractExpiration(token));
            return R.success(loginVo);
        } else {
            throw new AuthenticationServiceException("用户信息缓存失败:" + username);
        }
    }
}
