package com.myss.web.service.impl;

import com.myss.web.domain.bo.CustomUserDetails;
import com.myss.web.service.MultiParamUserDetailsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.BooleanUtils;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 缓存用户详情服务，通过 bean 方式创建
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CacheAuthenticationUserDetailsService implements MultiParamUserDetailsService {

    /**
     * 用户详细信息缓存服务
     */
    private final UserDetailsCacheService userDetailsCacheService;

    @Override
    public UserDetails loadUserByUsername(String username) throws
                                                           UsernameNotFoundException {
        // 校验用户名非空
        if (!StringUtils.hasText(username)) {
            throw new UsernameNotFoundException("用户名不能为空");
        }

        //  先查 Redis 缓存
        final CustomUserDetails userCache = userDetailsCacheService.getUserCache(username);

        // 缓存命中：直接返回
        // 处理空值标记（防缓存穿透）
        if (userCache == null) {
            log.info("Redis缓存未命中，用户不存在：{}", username);
            throw new UsernameNotFoundException("用户不存在：" + username);
        } else if (BooleanUtils.isNotFalse(userCache.getEnabled())) {
            log.info("Redis缓存命中，用户未启用：{}", username);
            return userCache;
        } else {
            log.info("Redis缓存命中，加载用户：{}", username);
            return userCache;
        }
    }

    @Override
    public UserDetails loadUserByUsernameAndUuid(String username, String uuid) throws
                                                                               UsernameNotFoundException {
        // 校验用户名非空
        if (!StringUtils.hasText(username)) {
            throw new UsernameNotFoundException("用户名不能为空");
        }

        // 校验 uuid 非空
        if (!StringUtils.hasText(uuid)) {
            throw new UsernameNotFoundException("uuid 不能为空");
        }

        //  先查 Redis 缓存
        final CustomUserDetails userCache = userDetailsCacheService.getUserCache(username, uuid);

        // 缓存命中：直接返回
        // 处理空值标记（防缓存穿透）
        if (userCache == null) {
            log.info("Redis缓存未命中，用户不存在：{}", username);
            throw new UsernameNotFoundException("用户不存在：" + username);
        } else if (BooleanUtils.isNotFalse(userCache.getEnabled())) {
            log.info("Redis缓存命中，用户未启用：{}", username);
            return userCache;
        } else {
            log.info("Redis缓存命中，加载用户：{}", username);
            return userCache;
        }
    }
}