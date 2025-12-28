package com.myss.gateway.util;

import com.myss.component.config.JwtConfig;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.function.Function;

/**
 * JWT 生成/验证工具类（适配 JDK 25）
 */
@Component
@RequiredArgsConstructor
public class JwtUtil {

    private final JwtConfig jwtConfig;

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
     * 检查 Token 是否过期，检验通过返回true，检验未通过返回false
     */
    public boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    /**
     * 获取 Token 过期时间
     */
    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    /**
     * 从请求头中提取原始 Token
     */
    public String extractToken(ServerHttpRequest request) {
        return request.getHeaders()
                .getFirst(jwtConfig.getHeader());
    }

    /**
     * 从请求头中提取 Token，并移除前缀
     */
    public String extractTokenAndRemoveBearerPrefix(ServerHttpRequest request) {
        String authHeader = request.getHeaders()
                .getFirst(jwtConfig.getHeader());
        return removeBearerPrefix(authHeader);
    }

    /**
     * 移除 Bearer 前缀
     *
     * @param authHeader 认证头
     * @return 处理后的 accessToken
     */
    public String removeBearerPrefix(String authHeader) {
        if (StringUtils.hasText(authHeader) && authHeader.startsWith(jwtConfig.getPrefix())) {
            return authHeader.substring(jwtConfig.getPrefix()
                    .length());
        }
        return authHeader;
    }
}