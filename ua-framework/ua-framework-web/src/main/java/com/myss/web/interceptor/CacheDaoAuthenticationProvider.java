package com.myss.web.interceptor;

import com.myss.web.service.impl.CacheAuthenticationUserDetailsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;

/**
 * 自定义认证提供者（替代弃用的 DaoAuthenticationProvider）
 * 复刻原 DaoAuthenticationProvider 核心逻辑，且支持扩展（如验证码、密码过期校验）
 */
@Slf4j
@Component
@RequiredArgsConstructor(onConstructor_ = {@Lazy})
public class CacheDaoAuthenticationProvider implements AuthenticationProvider {

    private final CacheAuthenticationUserDetailsService cacheAuthenticationUserDetailsService;

    private final PasswordEncoder passwordEncoder;

    /**
     * 核心认证逻辑：用户名密码校验
     */
    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        // 1. 提取认证参数（用户名+密码）
        String username = authentication.getName();
        String password = (String) authentication.getCredentials();

        // 2. 校验参数非空
        Assert.hasText(username, "用户名不能为空");
        Assert.hasText(password, "密码不能为空");

        // 3. 查询用户信息（通过自定义 UserDetailsService）
        UserDetails userDetails;
        try {
            userDetails = cacheAuthenticationUserDetailsService.loadUserByUsernameAndUuid(username,"");
        } catch (UsernameNotFoundException e) {
            // 隐藏用户不存在异常（防止用户名枚举）
            throw new BadCredentialsException("用户名或密码错误");
        }

        // 4. 密码校验（核心）
        if (!passwordEncoder.matches(password, userDetails.getPassword())) {
            log.warn("用户 {} 密码校验失败", username);
            throw new BadCredentialsException("用户名或密码错误");
        }

        // 5. 扩展校验（可选：如账户是否过期、锁定、禁用）
        if (!userDetails.isEnabled()) {
            throw new BadCredentialsException("账户已禁用");
        }
        if (!userDetails.isAccountNonLocked()) {
            throw new BadCredentialsException("账户已锁定");
        }
        if (!userDetails.isCredentialsNonExpired()) {
            throw new BadCredentialsException("密码已过期");
        }

        // 6. 认证成功：返回带权限的 Authentication
        return new UsernamePasswordAuthenticationToken(
                userDetails,       // 认证主体（用户信息）
                null,              // 凭证（密码，认证后置空）
                userDetails.getAuthorities() // 用户权限
        );
    }

    /**
     * 声明仅支持「用户名密码认证」
     */
    @Override
    public boolean supports(Class<?> authentication) {
        // 仅处理 UsernamePasswordAuthenticationToken 类型的认证请求
        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
    }
}