//package com.myss.web.filter;
//
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import lombok.extern.slf4j.Slf4j;
//import org.jspecify.annotations.NonNull;
//import org.springframework.core.Ordered;
//import org.springframework.core.annotation.Order;
//import org.springframework.web.filter.AbstractRequestLoggingFilter;
//
//import java.io.IOException;
//
//@Slf4j
//@Order(Ordered.HIGHEST_PRECEDENCE)
//public class CommonsLoggingFilter extends AbstractRequestLoggingFilter {
//
//    @Override
//    protected void doFilterInternal(
//            @NonNull HttpServletRequest request, @NonNull HttpServletResponse response,
//            @NonNull FilterChain filterChain)
//            throws
//            ServletException,
//            IOException {
//        // 记录请求信息
//        if (logger.isInfoEnabled()) {
//            logger.info(formatRequest(request));
//        }
//
//        // 继续过滤链
//        filterChain.doFilter(request, response);
//
//        // 记录响应信息
//        if (logger.isInfoEnabled()) {
//            logger.info(formatResponse(response));
//        }
//    }
//
//    @Override
//    protected void beforeRequest(@NonNull HttpServletRequest request, @NonNull String message) {
//
//    }
//
//    @Override
//    protected void afterRequest(@NonNull HttpServletRequest request, @NonNull String message) {
//
//    }
//
//    private String formatRequest(HttpServletRequest request) {
//        // 根据配置格式化请求信息
//        // 包括请求头、请求参数、请求体等
//        return "";
//    }
//
//    private String formatResponse(HttpServletResponse response) {
//        // 根据配置格式化响应信息
//        // 包括状态码、响应头等
//        return "";
//    }
//}
