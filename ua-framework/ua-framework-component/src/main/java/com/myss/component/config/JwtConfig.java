package com.myss.component.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * JWT 配置
 */
@Data
@Configuration
@ConfigurationProperties(prefix = "jwt")  // 文件上传 配置前缀
public class JwtConfig {

    /**
     * 密钥
     */
    private String secret;

    /**
     * 过期时间：2小时（单位：秒）
     */
    private Long expire;

    /**
     * 请求头名称
     */
    private String header;

    /**
     * 令牌前缀
     */
    private String prefix;

}
