package com.myss.web.util;


import com.myss.component.config.JwtConfig;
import com.myss.web.domain.bo.CustomUserDetails;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/**
 * JWT 生成/验证工具类（适配 JDK 25）
 */
@Component
@RequiredArgsConstructor
public class JwtUtil {

    private final JwtConfig jwtConfig;

    /**
     * 生成 JWT Token
     * @param userDetails Spring Security 用户信息
     * @return 加密后的 Token 字符串
     */
    public String generateToken(CustomUserDetails userDetails) {
        // 构建自定义载荷
        Map<String, Object> claims = new HashMap<>();
        claims.put("username", userDetails.getUsername());
        claims.put("uuid", userDetails.getUuid());
        claims.put("roles", userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList()
        );

        // 生成 JWT Token
        return Jwts.builder()
                .claims(claims)
                // 设置主题（用户名）
                .subject(userDetails.getUsername())
                // 设置签发时间
                .issuedAt(new Date())
                // 设置过期时间
                .expiration(new Date(System.currentTimeMillis() + jwtConfig.getExpire() * 1000))
                // 签名（新版本省略算法参数，默认 HS256）
                .signWith(getSecretKey())
                // 压缩生成最终 Token
                .compact();
    }

    /**
     * 获取加密密钥（规范密钥生成方式，避免密钥长度不足导致的异常）
     *
     * @return SecretKey 对称加密密钥
     */
    private SecretKey getSecretKey() {
        // 注意：密钥长度需 >= 32 位（256 位），否则会抛出 InvalidKeyException
        return Keys.hmacShaKeyFor(jwtConfig.getSecret()
                .getBytes());
    }

    /**
     * 从 Token 中获取用户名
     */
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    /**
     * 从 Token 中获取 UUID
     *
     * @param token 代币
     * @return {@link String }
     */
    public String extractUuid(String token) {
        return extractClaim(
                token,
                claims -> claims.get("uuid", String.class)
        );
    }

    /**
     * 提取 Token 中的指定载荷
     */
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    /**
     * 提取 Token 中的所有载荷
     *
     * @param token JWT 令牌字符串
     * @return 载荷对象 Claims
     * @throws JwtException Token 无效/过期/签名错误等异常
     */
    private Claims extractAllClaims(String token) {
        //  获取签名密钥（与生成 Token 时的密钥一致）
        SecretKey secretKey = getSecretKey();
        // 解析 Token 并提取载荷
        return Jwts.parser()
                .verifyWith(secretKey)
                // 构建解析器
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    /**
     * 验证 Token 是否有效
     */
    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername())) && !isTokenExpired(token);
    }

    /**
     * 检查 Token 是否过期
     */
    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    /**
     * 获取 Token 过期时间
     */
    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    /**
     * 从请求头中提取 Token
     */
    public String extractToken(HttpServletRequest request) {
        String authHeader = request.getHeader(jwtConfig.getHeader());
        if (StringUtils.hasText(authHeader) && authHeader.startsWith(jwtConfig.getPrefix())) {
            return authHeader.substring(jwtConfig.getPrefix()
                    .length());
        }
        return null;
    }


}