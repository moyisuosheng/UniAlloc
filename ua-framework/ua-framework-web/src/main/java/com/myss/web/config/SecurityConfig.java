package com.myss.web.config;

import com.myss.web.filter.JwtAuthenticationFilter;
import com.myss.web.interceptor.CacheDaoAuthenticationProvider;
import com.myss.web.point.JwtAccessDeniedHandler;
import com.myss.web.point.JwtAuthenticationEntryPoint;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Spring Security 核心配置（适配 3.5.8 + JDK 25）
 * 改造点：移除 DaoAuthenticationProvider，替换为自定义 CacheDaoAuthenticationProvider
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity(
        prePostEnabled = true,
        securedEnabled = true,
        jsr250Enabled = true
)
@RequiredArgsConstructor(onConstructor_ = {@Lazy})
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;

    private final JwtAccessDeniedHandler jwtAccessDeniedHandler;

    /**
     * 注入自定义认证提供者（替代原 DaoAuthenticationProvider）
     */
    private final CacheDaoAuthenticationProvider cacheDaoAuthenticationProvider;

    /**
     * 核心过滤器链配置（仅替换认证提供者）
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 1. 关闭 CSRF（JWT 模式无需）
                .csrf(AbstractHttpConfigurer::disable)
                // 2. 关闭 HTTP 基本认证
                .httpBasic(AbstractHttpConfigurer::disable)
                // 3. 无状态会话（JWT 核心）
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                // 4. 授权规则
                .authorizeHttpRequests(auth -> auth
                        // 公开接口：无需认证
                                .requestMatchers("/public/**")
                                .permitAll()
                        // 普通用户接口：允许 USER 和 ADMIN 角色访问（管理员可看）
//                        .requestMatchers("/api/test/user")
//                        .hasAnyRole("USER", "ADMIN")
                        // 管理员接口：仅允许 ADMIN 角色访问（普通用户看不了）
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        // 其余接口：需认证
                        .anyRequest().authenticated()
                )
                // 5. 异常处理（保留原有）
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint(jwtAuthenticationEntryPoint)
                        .accessDeniedHandler(jwtAccessDeniedHandler)
                )
                // 6. 添加 JWT 过滤器（保留原有）
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                // 7. 替换为自定义认证提供者（核心改造点）
                .authenticationProvider(cacheDaoAuthenticationProvider);

        return http.build();
    }
}