package com.myss.web.service.impl;

import com.myss.component.config.JwtConfig;
import com.myss.web.convertor.UserDetailsConvertor;
import com.myss.web.domain.bo.CacheUserDetails;
import com.myss.web.domain.bo.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

/**
 * 用户详细信息缓存服务
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserDetailsCacheService {

    /**
     * Redis 模板
     */
    private final RedisTemplate<String, CacheUserDetails> redisTemplate;

    /**
     * 用户详情转换器
     */
    private final UserDetailsConvertor userDetailsConvertor;

    /**
     * JWT 配置
     */
    private final JwtConfig jwtConfig;

    /**
     * 缓存配置常量（可提取到配置类，此处简化）
     */
    private static final String USER_CACHE_PREFIX = "sys:security:user:"; // 缓存 Key 前缀

    /**
     * 空值标记（防缓存穿透）
     */
    private static final CustomUserDetails CACHE_NULL_MARK = new CustomUserDetails(null, null, null, null, null, false);

    /**
     * 检查用户缓存，存在则返回：true，不存在则返回：false
     *
     * @param userDetails 用户详情
     * @return {@link Boolean }
     */
    public Boolean checkUserCache(CustomUserDetails userDetails) {

        return redisTemplate.hasKey(this.cacheKey(userDetails.getUsername(), userDetails.getUuid()));
    }

    /**
     * 检查用户缓存
     *
     * @param username 用户名
     * @param uuid     UUID
     * @return {@link Boolean }
     */
    public Boolean checkUserCache(String username, String uuid) {

        return redisTemplate.hasKey(this.cacheKey(username, uuid));
    }

    /**
     * 设置用户缓存，true：设置成功，false；设置失败
     *
     * @param userDetails 用户详情
     * @return {@link Boolean }
     */
    public Boolean setUserCache(@NotNull CustomUserDetails userDetails) {
        final String cacheKey = this.cacheKey(userDetails.getUsername(), userDetails.getUuid());
        final Long expire = jwtConfig.getExpire();

        return redisTemplate.opsForValue()
                .setIfAbsent(cacheKey, userDetailsConvertor.bo2bo(userDetails), expire, TimeUnit.SECONDS);
    }

    /**
     * 获取用户缓存
     *
     * @param username 用户名
     * @return {@link Boolean }
     */
    public CustomUserDetails getUserCache(String username) {
        final String cacheKey = this.cacheKey(username);
        final CacheUserDetails cacheUserDetails = redisTemplate.opsForValue()
                .get(cacheKey);
        if (null == cacheUserDetails) {
            return null;
        } else {
            return userDetailsConvertor.bo2bo(cacheUserDetails);
        }
    }

    /**
     * 获取用户缓存
     *
     * @param username 用户名
     * @param uuid     UUID
     * @return {@link Boolean }
     */
    public CustomUserDetails getUserCache(String username, String uuid) {
        final String cacheKey = this.cacheKey(username, uuid);

        final CacheUserDetails cacheUserDetails = redisTemplate.opsForValue()
                .get(cacheKey);
        if (null == cacheUserDetails) {
            return null;
        } else {
            return userDetailsConvertor.bo2bo(cacheUserDetails);
        }
    }

    /**
     * 清理指定用户缓存（用户信息修改/删除时调用）
     *
     * @param username 用户名
     */
    public void clearUserCache(String username, String uuid) {
        if (StringUtils.isNotBlank(username) && StringUtils.isNotBlank(uuid)) {
            final String cacheKey = cacheKey(username, uuid);
            redisTemplate.delete(cacheKey);
            log.info("用户 {} 缓存已清理", username);
        }
    }

    /**
     * 清理指定用户缓存（用户信息修改/删除时调用）
     *
     * @param username 用户名
     */
    public void clearUserCache(String username) {
        if (StringUtils.isNotBlank(username)) {
            final String cacheKey = cacheKey(username);
            redisTemplate.delete(cacheKey);
            log.info("用户 {} 缓存已清理", username);
        }
    }

    /**
     * 缓存密钥
     *
     * @param username 用户名
     * @param uuid     UUID
     * @return {@link String }
     */
    private String cacheKey(String username, String uuid) {
        return USER_CACHE_PREFIX + username + ":" + uuid;
    }

    /**
     * 缓存密钥
     *
     * @param username 用户名
     * @return {@link String }
     */
    private String cacheKey(String username) {
        return USER_CACHE_PREFIX + username;
    }

    /**
     * 清理所有用户缓存（如角色批量修改时调用）
     */
    public void clearAllUserCache() {
        redisTemplate.delete(redisTemplate.keys(USER_CACHE_PREFIX + "*"));
        log.info("所有用户认证缓存已批量清理");
    }

}
