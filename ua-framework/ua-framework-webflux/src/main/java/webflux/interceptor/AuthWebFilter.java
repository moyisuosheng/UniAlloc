package webflux.interceptor;//package com.myss.web.interceptor;
//
//import com.fasterxml.jackson.core.JsonProcessingException;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.myss.commons.constants.Constants;
//import com.myss.commons.model.bo.AuthInfo;
//import lombok.RequiredArgsConstructor;
//import org.apache.commons.lang3.StringUtils;
//import org.jetbrains.annotations.NotNull;
//import org.springframework.http.HttpStatus;
//import org.springframework.stereotype.Component;
//import org.springframework.web.reactive.function.client.ClientRequest;
//import org.springframework.web.reactive.function.client.ExchangeFilterFunction;
//import org.springframework.web.server.ServerWebExchange;
//import org.springframework.web.server.WebFilter;
//import org.springframework.web.server.WebFilterChain;
//import reactor.core.publisher.Mono;
//import reactor.util.context.Context;
//
//@Component
//@RequiredArgsConstructor
//public class AuthWebFilter implements WebFilter {
//
//    private final ObjectMapper objectMapper;
//
//    /**
//     * 滤波器
//     *
//     * @param exchange 交换
//     * @param chain    链
//     * @return {@link Mono }<{@link Void }>
//     */
//    @Override
//    public @NotNull Mono<Void> filter(ServerWebExchange exchange, @NotNull WebFilterChain chain) {
//        String json = exchange.getRequest()
//                .getHeaders()
//                .getFirst(Constants.PAYLOAD);
//
//        // 未携带则反馈401
//        if (StringUtils.isEmpty(json)) {
//            exchange.getResponse()
//                    .setStatusCode(HttpStatus.UNAUTHORIZED);
//            return exchange.getResponse()
//                    .setComplete();
//        }
//
//        try {
//            AuthInfo authInfo = objectMapper.readValue(json, AuthInfo.class);
//            // 关键：使用 transformDeferredContextual 将 authInfo 写入 Reactor Context
//            return chain.filter(exchange)
//                    .contextWrite(Context.of(Constants.Auth.AUTH_INFO_KEY, authInfo));
//        } catch (Exception e) {
//            exchange.getResponse()
//                    .setStatusCode(HttpStatus.BAD_REQUEST);
//            return exchange.getResponse()
//                    .setComplete();
//        }
//    }
//
//    /**
//     * 认证过滤器
//     *
//     * @return {@link ExchangeFilterFunction }
//     */
//    private ExchangeFilterFunction authenticationFilter() {
//        // 注意：方法签名上不再需要 throws
//        return (request, next) -> Mono.deferContextual(contextView -> {
//            AuthInfo authInfo = contextView.getOrDefault(Constants.Auth.AUTH_INFO_KEY, null);
//            if (authInfo != null) {
//                try {
//                    final String json = objectMapper.writeValueAsString(authInfo);
//                    ClientRequest newRequest = ClientRequest.from(request)
//                            .header(Constants.PAYLOAD, json)
//                            .build();
//                    return next.exchange(newRequest);
//                } catch (JsonProcessingException e) {
//                    // 捕获异常，并将其转换为一个错误信号，在响应式链中传播
//                    return Mono.error(new RuntimeException("序列化认证信息失败", e));
//                    // 或者，如果你有自定义的业务异常，可以返回：Mono.error(new YourBizException(...))
//                }
//            }
//            // 如果没有认证信息，则原样转发请求（或根据业务逻辑返回错误）
//            return next.exchange(request);
//        });
//    }
//}