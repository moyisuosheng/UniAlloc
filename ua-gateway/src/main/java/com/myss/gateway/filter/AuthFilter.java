package com.myss.gateway.filter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.myss.commons.constants.Constants;
import com.myss.commons.model.bo.AuthInfo;
import com.myss.gateway.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

/**
 * 用户权限校验全局过滤器
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class AuthFilter implements GlobalFilter, Ordered {


    /**
     * Redis 模板
     */
    private final RedisTemplate<String, AuthInfo> redisTemplate;

    /**
     * 对象映射器
     */
    private final ObjectMapper objectMapper;

    /**
     * JWT util
     */
    private final JwtUtil jwtUtil;

    /**
     * 过滤器
     *
     * @param exchange 交换
     * @param chain    链
     * @return {@link Mono}<{@link Void}>
     */
    @SneakyThrows
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        // 移除 载荷 的请求头，避免伪造模拟
        exchange = this.removeLoginUser(exchange, Constants.PAYLOAD);
        // 1.获取request和response
        ServerHttpRequest request = exchange.getRequest();
        ServerHttpResponse response = exchange.getResponse();
        // 2.放行一部分url
        // 2-1 获取客户端请求url地址
        String path = request.getURI()
                .getPath();
        log.info("path:{}", path);
        // 2-2 判断部分地址放行
        if (path.contains("/api/system/auth/v1/login") || path.contains("/api/system/public/auth/v1/login")) {
            return chain.filter(exchange);
        }
        // 3.获取请求头原始token
        final String authHeader = jwtUtil.extractToken(request);
        if (null == authHeader) {
            response.setStatusCode(HttpStatus.UNAUTHORIZED);
            // 返回权限不足
            return response.setComplete();
        }

        final String token = jwtUtil.removeBearerPrefix(authHeader);

        // 4.校验token合法性
        if (jwtUtil.isTokenExpired(token)) {
            response.setStatusCode(HttpStatus.UNAUTHORIZED);
            // 返回权限不足
            return response.setComplete();
        }


        // Base64 编码（URL 安全，避免特殊字符）
        String base64Payload = Base64.getUrlEncoder()
                .encodeToString("".getBytes(StandardCharsets.UTF_8));

        // 构建新的Request，将用户信息设置到request头
        ServerHttpRequest httpRequest = request.mutate()
                .header(Constants.PAYLOAD, base64Payload)
                // 可选：添加头时指定编码，避免特殊字符问题
//                .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .build();

        // 构建新的 Exchange 并传入过滤器链
        ServerWebExchange newExchange = exchange.mutate()
                .request(httpRequest)
                .build();

        // 9.放行,放行时使用新的 Exchange
        return chain.filter(newExchange);
    }

    /**
     * 移除请求头的用户
     *
     * @param exchange 请求
     * @return 请求
     */
    public ServerWebExchange removeLoginUser(ServerWebExchange exchange, String headerKey) {
        // 如果不包含，直接返回
        if (!exchange.getRequest()
                .getHeaders()
                .containsKey(headerKey)) {
            return exchange;
        }
        // 如果包含，则移除。参考 RemoveRequestHeaderGatewayFilterFactory 实现
        ServerHttpRequest request = exchange.getRequest()
                .mutate()
                .headers(httpHeaders -> httpHeaders.remove(headerKey))
                .build();
        return exchange.mutate()
                .request(request)
                .build();
    }

    /**
     * 过滤器执行顺序
     *
     * @return int
     */
    @Override
    public int getOrder() {
        return -1;
    }
}
