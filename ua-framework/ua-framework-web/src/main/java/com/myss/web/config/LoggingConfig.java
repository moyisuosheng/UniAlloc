//package com.myss.web.config;
//
//import com.myss.web.filter.CommonsLoggingFilter;
//import jakarta.servlet.DispatcherType;
//import org.springframework.boot.web.servlet.FilterRegistrationBean;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import java.util.EnumSet;
//
///**
// * 日志配置，默认的CommonsRequestLoggingFilter日志级别为debug
// */
//@Configuration
//public class LoggingConfig {
//
//    @Bean
//    public FilterRegistrationBean<CommonsLoggingFilter> loggingFilter() {
//        FilterRegistrationBean<CommonsLoggingFilter> registrationBean = new FilterRegistrationBean<>();
//        CommonsLoggingFilter filter = new CommonsLoggingFilter();
//
//        // 设置记录的请求信息级别
//        filter.setIncludeClientInfo(true);
//        filter.setIncludeQueryString(true);
//        filter.setIncludePayload(true);
//        filter.setIncludeHeaders(true);
//        filter.setAfterMessagePrefix("REQUEST DATA : ");
//
//        registrationBean.setFilter(filter);
//        registrationBean.setDispatcherTypes(EnumSet.allOf(DispatcherType.class));
//        return registrationBean;
//    }
//}
