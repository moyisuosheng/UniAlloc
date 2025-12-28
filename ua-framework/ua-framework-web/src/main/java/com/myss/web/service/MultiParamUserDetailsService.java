package com.myss.web.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

/**
 * 扩展 UserDetailsService，支持多参数查询
 */
public interface MultiParamUserDetailsService extends UserDetailsService {

    /**
     * 带两个参数的用户查询方法（自定义）
     *
     * @param username 用户名
     * @param uuid     UUID
     * @return UserDetails
     * @throws UsernameNotFoundException 用户名未找到例外
     */
    UserDetails loadUserByUsernameAndUuid(String username, String uuid) throws
                                                                        UsernameNotFoundException;
}