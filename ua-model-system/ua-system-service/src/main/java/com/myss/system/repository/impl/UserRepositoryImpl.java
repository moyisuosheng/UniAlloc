package com.myss.system.repository.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.myss.commons.constants.Constants;
import com.myss.commons.enums.ResultCode;
import com.myss.commons.model.dto.LoginDto;
import com.myss.commons.model.dto.RegisterDto;
import com.myss.commons.model.vo.R;
import com.myss.commons.model.vo.system.LoginVo;
import com.myss.commons.model.vo.system.UserVo;
import com.myss.commons.utils.AuthInfoHolder;
import com.myss.commons.utils.JwtUtils;
import com.myss.commons.utils.MD5Util;
import com.myss.system.convertor.UserConvertor;
import com.myss.system.domain.User;
import com.myss.system.mapper.UserMapper;
import com.myss.system.repository.UserRepository;
import com.myss.web.exception.CustomException;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * 用户服务 impl
 */
@Service
@RequiredArgsConstructor
public class UserRepositoryImpl extends ServiceImpl<UserMapper, User> implements UserRepository {

    /**
     * Redis 模板
     */
    private final RedisTemplate<String, User> redisTemplate;

    private final UserConvertor userConvertor;


    /**
     * 用户登录
     *
     * @param loginDto 登录 dto
     * @return {@link R}
     */
    @Override
    public LoginVo login(LoginDto loginDto) {
        // 1.非空判断
        String password = loginDto.getPassword();
        String phone = loginDto.getPhone();
        // 有一个不合法，就返回自定义异常
        if (StringUtils.isBlank(phone) || StringUtils.isBlank(password)) {
            throw new CustomException(ResultCode.DATA_ERROR);
        }
        //
        String md5Password = MD5Util.md5(password);
        // 2.根据手机号查询数据库
        LambdaQueryWrapper<User> qw = new LambdaQueryWrapper<>();
        qw.eq(User::getPhone, phone);
        qw.eq(User::getPassword, md5Password);
        User user = this.getOne(qw); // 调用本类的方法
        // 3.判断用户是否存在
        if (user == null) {
            throw new CustomException(ResultCode.LOGIN_ERROR);
        }
        // 5.登录成功，jwt制作token
        String token = getToken(user);
        // 7.返回结果
        LoginVo vo = new LoginVo();
        vo.setAccessToken(token);
        vo.setNickname(user.getNickname());
        vo.setPhone(user.getPhone());
        return vo;
    }

    private String getToken(User user) {
        Map<String, Object> userMap = new HashMap<>();
        userMap.put("userId", user.getId());
        userMap.put("nickname", user.getNickname());
        String token = JwtUtils.createToken(userMap);
        // 6.user存入redis（敏感数据+有效期）
        redisTemplate.opsForValue()
                .set(Constants.User.USER_ID + user.getId(), user, Duration.ofMinutes(180));
        return token;
    }

    /**
     * 通过 id 获取 User
     *
     * @param userId 用户 id
     * @return {@link R}
     */
    @Override
    public UserVo findById(Long userId) {
        User user = redisTemplate.opsForValue()
                .get(Constants.User.USER_ID + userId);
        return userConvertor.po2vo(user);
    }

    /**
     * 修改密码
     *
     * @param dto DTO
     * @return {@link R}
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public String updateByPassword(LoginDto dto) {

        Long userId = AuthInfoHolder.getUserId();

        String confirmPwd = dto.getConfirmPassword();
        String password = dto.getPassword();
        String phone = dto.getPhone();

        if (StringUtils.isBlank(password) || StringUtils.isBlank(phone)) {
            throw new CustomException(ResultCode.DATA_ERROR);
        }

        if (!Objects.equals(confirmPwd, password)) {
            throw new CustomException(ResultCode.LOGIN_ERROR);
        }

        LambdaQueryWrapper<User> qw = new LambdaQueryWrapper<>();
        qw.eq(User::getPhone, phone);
        qw.eq(User::getId, userId);
        User user = this.getOne(qw);

        String md5 = MD5Util.md5(dto.getPassword());
        user.setPassword(md5);

        this.updateById(user);

        return "";
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public LoginVo register(RegisterDto dto) {

        if (!Objects.equals(dto.getPassword(), dto.getConfirmPassword())) {
            throw new CustomException(ResultCode.DATA_ERROR);
        }

        final boolean exists = this.exists(new LambdaQueryWrapper<User>().eq(User::getPhone, dto.getPhone()));

        if (exists) {
            throw new CustomException(ResultCode.USER_ALREADY_EXISTS);
        }

        final User user = userConvertor.dto2po(dto);

        this.save(user);

        // 5.登录成功，jwt制作token
        String token = getToken(user);

        final LoginVo loginVo = new LoginVo();
        loginVo.setPhone(dto.getPhone());
        loginVo.setNickname(user.getNickname());
        loginVo.setAccessToken(token);

        return loginVo;
    }
}




