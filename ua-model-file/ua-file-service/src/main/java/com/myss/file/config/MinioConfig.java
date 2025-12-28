package com.myss.file.config;

import io.minio.MinioClient;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Minio配置属性类
 */
@ConfigurationProperties(prefix = "minio")  // 文件上传 配置前缀
@Configuration
@Data
public class MinioConfig {

    /**
     * 访问密钥
     */
    private String accessKey;

    /**
     * 秘密密钥
     */
    private String secretKey;

    /**
     * 桶
     */
    private String bucket;

    /**
     * 端点
     */
    private String endpoint;

    /**
     * 域
     */
    private String domain;

    @Bean
    public MinioClient minioClient() {
        return MinioClient.builder()
                .credentials(this.getAccessKey(), this.getSecretKey())
                .endpoint(this.getEndpoint())
                .build();
    }
}