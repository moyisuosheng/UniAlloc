//package com.myss.system.config;
//
//import com.myss.system.service.DataBaseAuthenticationUserDetailsService;
//import com.myss.web.filter.JwtAuthenticationFilter;
//import com.myss.web.interceptor.CacheDaoAuthenticationProvider;
//import com.myss.web.point.JwtAccessDeniedHandler;
//import com.myss.web.point.JwtAuthenticationEntryPoint;
//import lombok.RequiredArgsConstructor;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.context.annotation.Lazy;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.ProviderManager;
//import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
//import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.crypto.password.PasswordEncoder;
//
///**
// * Spring Security 核心配置（适配 3.5.8 + JDK 25）
// * 改造点：移除 DaoAuthenticationProvider，替换为自定义 CacheDaoAuthenticationProvider
// */
//@Configuration
//@EnableWebSecurity
//@EnableMethodSecurity(
//        prePostEnabled = true,
//        securedEnabled = true,
//        jsr250Enabled = true
//)
//@RequiredArgsConstructor(onConstructor_ = {@Lazy})
//public class SecurityConfig {
//
//    private final JwtAuthenticationFilter jwtAuthenticationFilter;
//
//    private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;
//
//    private final JwtAccessDeniedHandler jwtAccessDeniedHandler;
//
//    /**
//     * 注入自定义认证提供者（替代原 DaoAuthenticationProvider）
//     */
//    private final CacheDaoAuthenticationProvider cacheDaoAuthenticationProvider;
//
//
//    /**
//     * 注入目标 UserDetailsService（通过@Qualifier指定Bean名称）
//     *
//     * @param dataBaseUserDetailsService 数据库用户详情服务
//     * @param passwordEncoder            密码编码器
//     * @return {@link DaoAuthenticationProvider }
//     */
//    @Bean
//    public DaoAuthenticationProvider customDaoAuthenticationProvider(DataBaseAuthenticationUserDetailsService dataBaseUserDetailsService,
//            PasswordEncoder passwordEncoder) {
//        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
//        // 核心：绑定要执行的 UserDetailsService 实例
//        provider.setUserDetailsService(dataBaseUserDetailsService);
//        // 必须设置密码编码器（Spring Security 要求）
//        provider.setPasswordEncoder(passwordEncoder);
//        return provider;
//    }
//
//    /**
//     * 配置 AuthenticationManager，指定使用自定义的 DaoAuthenticationProvider
//     *
//     * @param customDaoAuthenticationProvider 自定义 DAO 认证提供商
//     * @return {@link AuthenticationManager }
//     */
//    @Bean
//    public AuthenticationManager customAuthenticationManager(
//            DaoAuthenticationProvider customDaoAuthenticationProvider) {
//        // ProviderManager 接收一个 AuthenticationProvider 列表，此处只加入目标Provider
//        return new ProviderManager(customDaoAuthenticationProvider);
//    }
//
//}