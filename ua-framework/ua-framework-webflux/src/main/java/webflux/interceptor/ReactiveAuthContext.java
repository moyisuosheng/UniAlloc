package webflux.interceptor;//package com.myss.web.interceptor;
//
//import com.myss.commons.constants.Constants;
//import com.myss.commons.model.bo.AuthInfo;
//import org.springframework.stereotype.Component;
//import reactor.core.publisher.Mono;
//
///**
// * WebFlux 场景下的 AuthInfo 获取工具（替代 ThreadLocal 版本）
// */
//@Component
//public class ReactiveAuthContext {
//
//    /**
//     * 从 Reactor Context 中获取 AuthInfo 的静态方法。
//     * 此方法必须在响应式链（如 flatMap 内部）中被调用。
//     */
//    public static Mono<AuthInfo> getAuthInfo() {
//        // Mono.deferContextual 允许你访问当前响应式链的 Context
//        return Mono.deferContextual(contextView -> {
//            AuthInfo authInfo = contextView.getOrDefault(Constants.Auth.AUTH_INFO_KEY, null);
//            if (authInfo != null) {
//                return Mono.just(authInfo);
//            } else {
//                // 如果上下文中没有，返回一个错误 Mono 或空 Mono
//                return Mono.error(new RuntimeException("未找到认证信息"));
//                // 或者 return Mono.empty();
//            }
//        });
//    }
//}