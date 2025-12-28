package com.myss.commons.utils;

import com.myss.commons.model.bo.AuthInfo;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtParserBuilder;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.apache.commons.lang3.StringUtils;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Map;

/**
 * JWT 工具类 (JDK 25 + JJWT 0.12+ 版本)
 */
public class JwtUtils {

    /**
     * accessToken 加密密钥（Base64编码，至少32字节）
     */
    private static final String TOKEN_ENCRYPT_KEY = "78a9f87d98f7a98f7d98a7f98d7a98f7d98a7f98d7a98f7d98a7f98d7a98f7d9";

    /**
     * 预生成的密钥（避免重复生成）
     */
    private static final SecretKey SECRET_KEY = generateKey();

    /**
     * JWT 实用程序
     */
    private JwtUtils() {
        throw new IllegalStateException("JwtUtils class");
    }

    /**
     * 创建 accessToken
     *
     * @param claimMaps claims 地图
     * @param expire    到期时间（分钟）
     * @return {@link String}
     */
    public static String createToken(Map<String, Object> claimMaps, int expire) {
        return Jwts.builder()
                .claims(claimMaps)
                .expiration(Date.from(Instant.now()
                        .plus(expire, ChronoUnit.MINUTES)))
                .signWith(SECRET_KEY)
                .compact();
    }

    /**
     * 创建 accessToken
     *
     * @param claimMaps claims 地图
     * @return {@link String}
     */
    public static String createToken(Map<String, Object> claimMaps) {
        return Jwts.builder()
                .claims(claimMaps)
                .signWith(SECRET_KEY)
                .compact();
    }

    /**
     * 生成密钥（使用新版API）
     *
     * @return {@link SecretKey}
     */
    private static SecretKey generateKey() {
        try {
            String keyString = System.getenv(TOKEN_ENCRYPT_KEY);
            if (StringUtils.isBlank(keyString)) {
                // 如果环境变量不存在，使用默认值
                keyString = TOKEN_ENCRYPT_KEY;
            }

            // 解码Base64字符串
            byte[] keyBytes = Decoders.BASE64.decode(keyString);

            // 确保密钥长度符合要求
            if (keyBytes.length < 32) {
                // 如果密钥太短，使用SHA-256扩展
                throw new IllegalArgumentException("密钥长度不足，HS256算法需要至少32字节（256位）");
            }

            // 生成密钥
            return Keys.hmacShaKeyFor(keyBytes);
        } catch (Exception e) {
            throw new RuntimeException("生成 JWT 密钥失败", e);
        }
    }

    /**
     * 获取密钥（供外部使用）
     *
     * @return {@link SecretKey}
     */
    public static SecretKey getSecretKey() {
        return SECRET_KEY;
    }

    /**
     * 验证 accessToken
     *
     * @param token 令牌
     * @return boolean
     */
    public static boolean verifyToken(String token) {
        if (StringUtils.isBlank(token)) {
            return false;
        }
        try {
            parserToken(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * 解析 accessToken
     *
     * @param token 令牌
     * @return {@link Jws}<{@link Claims}>
     */
    private static Jws<Claims> parserToken(String token) {
        token = removeBearerPrefix(token);

        JwtParserBuilder parserBuilder = Jwts.parser()
                .verifyWith(SECRET_KEY);

        return parserBuilder.build()
                .parseSignedClaims(token);
    }

    /**
     * 移除 Bearer 前缀
     *
     * @param token 原始 accessToken
     * @return 处理后的 accessToken
     */
    private static String removeBearerPrefix(String token) {
        if (StringUtils.isNotBlank(token) && token.startsWith("Bearer ")) {
            return token.substring(7)
                    .trim();
        }
        return token;
    }

    /**
     * 获取 accessToken 中的用户信息
     *
     * @param token 令牌
     * @return {@link AuthInfo}
     */
    public static AuthInfo getInfoFromToken(String token) {
        Jws<Claims> claimsJws = parserToken(token);
        Claims body = claimsJws.getPayload();

        return createAuthInfoFromClaims(body);
    }

    /**
     * 从 Claims 创建 AuthInfo
     *
     * @param claims JWT claims
     * @return {@link AuthInfo}
     */
    private static AuthInfo createAuthInfoFromClaims(Claims claims) {
        AuthInfo authInfo = new AuthInfo();

        // 安全地获取值，如果不存在则设为null
        authInfo.setUid(getLongSafely(claims, "userId"));
        authInfo.setNickname(getStringSafely(claims, "nickname"));
        authInfo.setCompanyId(getLongSafely(claims, "companyId"));
        authInfo.setCompanyName(getStringSafely(claims, "companyName"));

        return authInfo;
    }

    /**
     * 安全获取 Long 值
     *
     * @param claims claims
     * @param key    键
     * @return Long值或null
     */
    private static Long getLongSafely(Claims claims, String key) {
        try {
            return claims.get(key, Long.class);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 安全获取 String 值
     *
     * @param claims claims
     * @param key    键
     * @return String值或null
     */
    private static String getStringSafely(Claims claims, String key) {
        try {
            return claims.get(key, String.class);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 获取 accessToken 中的claims（扩展方法）
     *
     * @param token 令牌
     * @return {@link Claims}
     */
    public static Claims getClaimsFromToken(String token) {
        return parserToken(token).getPayload();
    }

    /**
     * 获取 accessToken 过期时间
     *
     * @param token 令牌
     * @return 过期时间 Date
     */
    public static Date getExpirationFromToken(String token) {
        return getClaimsFromToken(token).getExpiration();
    }

    /**
     * 检查 accessToken 是否过期
     *
     * @param token 令牌
     * @return 是否过期
     */
    public static boolean isTokenExpired(String token) {
        Date expiration = getExpirationFromToken(token);
        return expiration.before(new Date());
    }
}