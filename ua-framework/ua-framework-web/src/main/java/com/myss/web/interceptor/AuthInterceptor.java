//package com.myss.web.interceptor;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.myss.commons.constants.Constants;
//import com.myss.commons.model.bo.AuthInfo;
//import com.myss.commons.utils.AuthInfoHolder;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import lombok.RequiredArgsConstructor;
//import org.apache.commons.lang3.StringUtils;
//import org.jspecify.annotations.NonNull;
//import org.springframework.stereotype.Component;
//import org.springframework.web.servlet.HandlerInterceptor;
//
//import java.nio.charset.StandardCharsets;
//import java.util.Base64;
//
///**
// * 身份验证拦截器 (JDK 25 + Spring Boot 3.x + Jakarta Servlet 6.0)
// */
//@Component
//@RequiredArgsConstructor
//public class AuthInterceptor implements HandlerInterceptor {
//
//    private final ObjectMapper objectMapper;
//
//
//    /**
//     * 取出网关提供的 payload
//     *
//     * @param request  请求
//     * @param response 响应
//     * @param handler  处理器
//     * @return boolean
//     */
//    @Override
//    public boolean preHandle(
//            HttpServletRequest request, @NonNull HttpServletResponse response, @NonNull Object handler) {
//        //  取出Base64编码的payload头
//        String base64Json = request.getHeader(Constants.PAYLOAD);
//
//        // 安全检查 - 如果开启了身份验证但缺少payload
//        if (StringUtils.isEmpty(base64Json)) {
//            // 根据业务需求决定是否强制验证
//            // 如果不需要强制验证，可以只记录日志
//            handleMissingPayload(request, response);
//
//            // 如果没有payload，清除可能的旧数据并继续处理
//            AuthInfoHolder.remove();
//            return true;
//        } else {
//            try {
//                // Base64 解码（URL 安全模式）
//                byte[] decodeBytes = Base64.getUrlDecoder().decode(base64Json);
//                String json = new String(decodeBytes, StandardCharsets.UTF_8);
//                // 解析 json 为 AuthInfo 对象
//                AuthInfo authInfo = parseAuthInfo(json);
//
//                // 验证 authInfo 的合法性
//                if (isValidAuthInfo(authInfo)) {
//                    // 存入 ThreadLocal
//                    AuthInfoHolder.setAuthInfo(authInfo);
//
//                    // 可选：将authInfo设置为request属性，供后续使用
//                    setRequestAttributes(request, authInfo);
//                } else {
//                    // 如果authInfo无效，清理并记录日志
//                    handleInvalidAuthInfo(request, response);
//                    AuthInfoHolder.remove();
//                }
//            } catch (Exception e) {
//                // JSON 解析失败处理
//                handleJsonParseError(request, response, e);
//                AuthInfoHolder.remove();
//                // 或根据业务需求返回 false
//                return true;
//            }
//        }
//        // 放行
//        return true;
//    }
//
//    /**
//     * 解析 AuthInfo
//     *
//     * @param json JSON 字符串
//     * @return AuthInfo对象
//     * @throws Exception 解析异常
//     */
//    private AuthInfo parseAuthInfo(String json) throws
//                                                Exception {
//        return objectMapper.readValue(json, AuthInfo.class);
//    }
//
//    /**
//     * 验证 AuthInfo 的合法性
//     *
//     * @param authInfo 认证信息
//     * @return 是否有效
//     */
//    private boolean isValidAuthInfo(AuthInfo authInfo) {
//        if (authInfo == null) {
//            return false;
//        }
//
//        // 根据业务需求添加验证逻辑
//        // 示例：验证必要的字段是否存在
//        if (authInfo.getUid() == null || authInfo.getUid() <= 0) {
//            return false;
//        }
//
//        // 验证公司ID（如果业务需要）
////        if (authInfo.getCompanyId() == null || authInfo.getCompanyId() <= 0) {
////            return false;
////        }
//
//        return true;
//    }
//
//    /**
//     * 处理缺少 payload 的情况
//     *
//     * @param request  HTTP 请求
//     * @param response HTTP 响应
//     */
//    private void handleMissingPayload(HttpServletRequest request, HttpServletResponse response) {
//        // 记录日志
//        String requestUri = request.getRequestURI();
//        String method = request.getMethod();
//
//        // 可以根据业务需求决定是否设置响应状态
//        // 如果需要强制认证，可以这样：
//        // response.setStatus(HttpStatus.UNAUTHORIZED.value());
//        // response.getWriter().write("{\"code\":401,\"message\":\"Missing authentication payload\"}");
//
//        // 或者只是记录日志
//        System.out.printf("Missing payload for request: %s %s%n", method, requestUri);
//        // 实际项目中应该使用日志框架，如SLF4J
//    }
//
//    /**
//     * 处理无效的 AuthInfo
//     *
//     * @param request  HTTP 请求
//     * @param response HTTP 响应
//     */
//    private void handleInvalidAuthInfo(HttpServletRequest request, HttpServletResponse response) {
//        String requestUri = request.getRequestURI();
//        String method = request.getMethod();
//
//        // 记录日志
//        System.out.printf("Invalid auth info for request: %s %s%n", method, requestUri);
//
//        // 可选：设置响应状态
//        // response.setStatus(HttpStatus.UNAUTHORIZED.value());
//    }
//
//    /**
//     * 处理 JSON 解析错误
//     *
//     * @param request  HTTP 请求
//     * @param response HTTP 响应
//     * @param e        异常
//     */
//    private void handleJsonParseError(HttpServletRequest request, HttpServletResponse response, Exception e) {
//        String requestUri = request.getRequestURI();
//        String method = request.getMethod();
//
//        // 记录错误日志
//        System.out.printf(
//                "Failed to parse auth info for request: %s %s. Error: %s%n",
//                method, requestUri, e.getMessage()
//        );
//
//        // 可选：设置响应状态
//        // response.setStatus(HttpStatus.BAD_REQUEST.value());
//        // response.getWriter().write("{\"code\":400,\"message\":\"Invalid authentication payload format\"}");
//    }
//
//    /**
//     * 设置请求属性
//     *
//     * @param request  HTTP 请求
//     * @param authInfo 认证信息
//     */
//    private void setRequestAttributes(HttpServletRequest request, AuthInfo authInfo) {
//        // 将authInfo设置为请求属性，供后续处理器或控制器使用
//        request.setAttribute("authInfo", authInfo);
//        request.setAttribute("userId", authInfo.getUid());
//        request.setAttribute("companyId", authInfo.getCompanyId());
//    }
//
//    /**
//     * 删除线程绑定
//     *
//     * @param request  请求
//     * @param response 响应
//     * @param handler  处理器
//     * @param ex       异常
//     * @throws Exception 例外
//     */
//    @Override
//    public void afterCompletion(
//            @NonNull HttpServletRequest request, @NonNull HttpServletResponse response, @NonNull Object handler,
//            Exception ex) throws
//                          Exception {
//        try {
//            // 确保清理 ThreadLocal
//            AuthInfoHolder.remove();
//
//            // 可选：清理request中的属性
//            cleanupRequestAttributes(request);
//        } finally {
//            // 可以在这里添加一些资源清理或日志记录
//            if (ex != null) {
//                // 记录请求处理过程中的异常
//                logRequestCompletion(request, response, ex);
//            }
//        }
//    }
//
//    /**
//     * 清理请求属性
//     *
//     * @param request HTTP 请求
//     */
//    private void cleanupRequestAttributes(HttpServletRequest request) {
//        request.removeAttribute("authInfo");
//        request.removeAttribute("userId");
//        request.removeAttribute("companyId");
//    }
//
//    /**
//     * 记录请求完成日志
//     *
//     * @param request  HTTP 请求
//     * @param response HTTP 响应
//     * @param ex       异常
//     */
//    private void logRequestCompletion(HttpServletRequest request, HttpServletResponse response, Exception ex) {
//        String requestUri = request.getRequestURI();
//        String method = request.getMethod();
//        int status = response.getStatus();
//
//        System.out.printf(
//                "Request completed with error - Method: %s, URI: %s, Status: %d, Error: %s%n",
//                method, requestUri, status, ex.getMessage()
//        );
//    }
//
//    /**
//     * 检查是否需要认证（可选方法，可用于配置某些路径不需要认证）
//     *
//     * @param request HTTP 请求
//     * @return 是否需要认证
//     */
//    private boolean requiresAuthentication(HttpServletRequest request) {
//        String requestUri = request.getRequestURI();
//
//        // 定义不需要认证的路径
//        String[] excludedPaths = {
//                "/health",
//                "/actuator/health",
//                "/swagger-ui/",
//                "/v3/api-docs",
//                "/error"
//        };
//
//        for (String excludedPath : excludedPaths) {
//            if (requestUri.startsWith(excludedPath)) {
//                return false;
//            }
//        }
//
//        return true;
//    }
//}