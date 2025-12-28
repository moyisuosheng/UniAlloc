package webflux.config;//package com.myss.web.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.crypto.factory.PasswordEncoderFactories;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.provisioning.InMemoryUserDetailsManager;
//import org.springframework.security.web.SecurityFilterChain;
//
///**
// * SpringSecurity 5.4.x以上新用法配置
// * 为避免循环依赖，仅用于配置HttpSecurity
// * Created by macro on 2022/5/19.
// */
//@Configuration
//@EnableWebSecurity
////@EnableGlobalMethodSecurity(prePostEnabled = true)
//public class SecurityConfig {
//
//    /**
//     * 过滤链
//     *
//     * @param http HTTP 协议
//     * @return {@link SecurityFilterChain}
//     * @throws Exception 异常
//     */
//    @Bean
//    public SecurityFilterChain filterChain(HttpSecurity http) throws
//                                                              Exception {
//        return http
//                // 禁用 CSRF
//                .csrf(AbstractHttpConfigurer::disable)
//                // 禁用 CORS
//                .cors(AbstractHttpConfigurer::disable)
//                .authorizeHttpRequests(auth -> auth.requestMatchers("/", "/login", "/signup", "/logout")
//                        .permitAll()
//                        .requestMatchers("/api")
//                        .hasRole("ADMIN")
//                        .requestMatchers("/user")
//                        .hasRole("USER")
//                        .anyRequest()
//                        .authenticated())
//                .formLogin(login -> login.loginPage("/login")
//                        .usernameParameter("username")
//                        .passwordParameter("password")
//                        .loginProcessingUrl("/login")
//                        .defaultSuccessUrl("/user")
//                        .failureUrl("/login?error=true"))
//                .logout(logout -> logout.logoutUrl("/logout")
//                        .logoutSuccessUrl("/"))
//                .build();
//    }
//
//    /**
//     * 用户认证服务
//     * 账号：user；密码：123456
//     *
//     * @return {@link UserDetailsService}
//     */
//    @Bean
//    public UserDetailsService userDetailsService() {
//        //密码加密
//        PasswordEncoder encoder = PasswordEncoderFactories.createDelegatingPasswordEncoder();
//
//        //设置用户
//        UserDetails docUser = User.builder()
//                .username("user")
//                .password(encoder.encode("123456"))
//                // 用户权限
//                .roles("doc")
//                .build();
//        return new InMemoryUserDetailsManager(docUser);
//    }
//}
