//package com.myss.search.config;
//
//import lombok.extern.slf4j.Slf4j;
//import org.apache.kafka.clients.admin.NewTopic;
//import org.apache.kafka.clients.consumer.ConsumerConfig;
//import org.apache.kafka.clients.producer.ProducerConfig;
//import org.apache.kafka.clients.producer.ProducerRecord;
//import org.apache.kafka.clients.producer.RecordMetadata;
//import org.apache.kafka.common.TopicPartition;
//import org.apache.kafka.common.errors.SerializationException;
//import org.apache.kafka.common.serialization.StringDeserializer;
//import org.apache.kafka.common.serialization.StringSerializer;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.kafka.annotation.EnableKafka;
//import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
//import org.springframework.kafka.core.ConsumerFactory;
//import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
//import org.springframework.kafka.core.DefaultKafkaProducerFactory;
//import org.springframework.kafka.core.KafkaTemplate;
//import org.springframework.kafka.core.ProducerFactory;
//import org.springframework.kafka.listener.CommonErrorHandler;
//import org.springframework.kafka.listener.ContainerProperties;
//import org.springframework.kafka.listener.DeadLetterPublishingRecoverer;
//import org.springframework.kafka.listener.DefaultErrorHandler;
//import org.springframework.kafka.support.ProducerListener;
//import org.springframework.kafka.support.serializer.ErrorHandlingDeserializer;
//import org.springframework.kafka.support.serializer.JsonDeserializer;
//import org.springframework.kafka.support.serializer.JsonSerializer;
//import org.springframework.retry.RetryPolicy;
//import org.springframework.retry.backoff.FixedBackOffPolicy;
//import org.springframework.retry.policy.SimpleRetryPolicy;
//import org.springframework.retry.support.RetryTemplate;
//import org.springframework.util.backoff.BackOff;
//import org.springframework.util.backoff.FixedBackOff;
//
//import java.util.HashMap;
//import java.util.Map;
//
//@Slf4j
//@Configuration
//@EnableKafka
//public class KafkaConfig {
//
//    /**
//     * Kafka服务器地址 (对应之前docker-compose配置的端口)
//     */
//    private static final String BOOTSTRAP_SERVERS = "localhost:9092";
//
//    /**
//     * Kafka生产者配置（带重试机制）
//     */
//    @Bean
//    public Map<String, Object> producerConfigs() {
//        Map<String, Object> props = new HashMap<>();
//        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, BOOTSTRAP_SERVERS);
//        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
//        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class);
//
//        // ========== 生产者重试配置 ==========
//        // 重试次数
//        props.put(ProducerConfig.RETRIES_CONFIG, 3);
//        // 重试间隔(ms)
//        props.put(ProducerConfig.RETRY_BACKOFF_MS_CONFIG, 1000);
//
//        // 启用幂等性 (防止消息重复，确保Exactly-Once语义)
//        props.put(ProducerConfig.ENABLE_IDEMPOTENCE_CONFIG, true);
//        // 所有副本确认
//        props.put(ProducerConfig.ACKS_CONFIG, "all");
//        props.put(ProducerConfig.MAX_IN_FLIGHT_REQUESTS_PER_CONNECTION, 5);
//
//        // 生产端压缩 (可选，提高网络效率)
//        props.put(ProducerConfig.COMPRESSION_TYPE_CONFIG, "snappy");
//
//        // 批次和缓冲配置
//        props.put(ProducerConfig.BATCH_SIZE_CONFIG, 16384); // 16KB
//        props.put(ProducerConfig.LINGER_MS_CONFIG, 5); // 等待时间
//
//        // 请求超时配置
//        props.put(ProducerConfig.REQUEST_TIMEOUT_MS_CONFIG, 30000); // 30秒
//        props.put(ProducerConfig.DELIVERY_TIMEOUT_MS_CONFIG, 120000); // 2分钟
//
//        return props;
//    }
//
//    /**
//     * Kafka消费者配置（带重试和错误处理）
//     */
//    @Bean
//    public Map<String, Object> consumerConfigs() {
//        Map<String, Object> props = new HashMap<>();
//        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, BOOTSTRAP_SERVERS);
//        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, ErrorHandlingDeserializer.class);
//        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, ErrorHandlingDeserializer.class);
//
//        // 配置 ErrorHandlingDeserializer 委托的实际反序列化器
//        props.put(ErrorHandlingDeserializer.KEY_DESERIALIZER_CLASS, StringDeserializer.class);
//        props.put(ErrorHandlingDeserializer.VALUE_DESERIALIZER_CLASS, JsonDeserializer.class);
//        props.put(JsonDeserializer.TRUSTED_PACKAGES, "*"); // 信任所有包(生产环境应限制)
//
//        // ========== 消费者重试相关配置 ==========
//        // 每次poll最大记录数
//        props.put(ConsumerConfig.MAX_POLL_RECORDS_CONFIG, 500);
//        // 5分钟
//        props.put(ConsumerConfig.MAX_POLL_INTERVAL_MS_CONFIG, 300000);
//        // 10秒
//        props.put(ConsumerConfig.SESSION_TIMEOUT_MS_CONFIG, 10000);
//        // 3秒
//        props.put(ConsumerConfig.HEARTBEAT_INTERVAL_MS_CONFIG, 3000);
//
//        // 偏移量提交方式 (手动提交提供更精确的控制)
//        props.put(ConsumerConfig.ENABLE_AUTO_COMMIT_CONFIG, false);
//
//        // 消费组设置
//        props.put(ConsumerConfig.GROUP_ID_CONFIG, "my-application-group");
//
//        // 当没有初始偏移量或偏移量无效时的策略
//        props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");
//
//        return props;
//    }
//
//    /**
//     * 生产者工厂
//     */
//    @Bean
//    public ProducerFactory<String, Object> producerFactory() {
//        return new DefaultKafkaProducerFactory<>(producerConfigs());
//    }
//
//    /**
//     * KafkaTemplate (用于发送消息)
//     */
//    @Bean
//    public KafkaTemplate<String, Object> kafkaTemplate() {
//        KafkaTemplate<String, Object> template = new KafkaTemplate<>(producerFactory());
//
//        // 设置生产者监听器，监控发送结果
//        template.setProducerListener(new ProducerListener<String, Object>() {
//            @Override
//            public void onSuccess(ProducerRecord<String, Object> producerRecord, RecordMetadata recordMetadata) {
//                log.info(
//                        "消息发送成功: topic={}, partition={}, offset={}", producerRecord.topic(),
//                        recordMetadata.partition(), recordMetadata.offset()
//                );
//            }
//
//            @Override
//            public void onError(
//                    ProducerRecord<String, Object> producerRecord, RecordMetadata recordMetadata,
//                    Exception exception) {
//                log.error("消息发送失败: topic={}, key={}", producerRecord.topic(), producerRecord.key(), exception);
//            }
//        });
//
//        return template;
//    }
//
//    /**
//     * 消费者工厂
//     */
//    @Bean
//    public ConsumerFactory<String, Object> consumerFactory() {
//        return new DefaultKafkaConsumerFactory<>(consumerConfigs());
//    }
//
//    /**
//     * 通用错误处理器 (处理消费失败的重试逻辑)
//     */
//    @Bean
//    public CommonErrorHandler commonErrorHandler() {
//        // 固定间隔重试策略：重试3次，每次间隔2秒
//        BackOff fixedBackOff = new FixedBackOff(2000L, 3);
//
//        DefaultErrorHandler errorHandler = new DefaultErrorHandler(
//                (record, exception) -> {
//                    // 重试耗尽后的处理逻辑（可记录到数据库或发送到死信队列）
//                    log.error(
//                            "消息处理失败，已达最大重试次数: topic={}, key={}, offset={}", record.topic(),
//                            record.key(), record.offset(), exception
//                    );
//                    // 实际项目中，这里可以将消息转移到死信队列
//                    // deadLetterKafkaTemplate.send("dead-letter-topic", record.key(), record.value());
//                }, fixedBackOff
//        );
//
//        // 配置不重试的异常（如反序列化异常重试也没用）
//        errorHandler.addNotRetryableExceptions(SerializationException.class);
//
//        return errorHandler;
//    }
//
//    /**
//     * 升级版通用错误处理器 (整合死信队列转发)
//     */
//    @Bean
//    public CommonErrorHandler commonErrorHandler(KafkaTemplate<String, Object> kafkaTemplate) {
//        // 1. 创建死信发布恢复器 (核心组件)
//        DeadLetterPublishingRecoverer deadLetterRecoverer = new DeadLetterPublishingRecoverer(
//                kafkaTemplate,
//                // 解析器：决定死信发往哪个Topic和分区。这里使用默认规则：原Topic名 + "-dlt" 后缀
//                (record, exception) -> new TopicPartition(record.topic() + ".DLT", record.partition())
//        );
//
//        // 2. 配置重试策略：固定间隔重试3次，每次间隔2秒
//        // 最多尝试4次 (1次原始 + 3次重试)
//        FixedBackOff fixedBackOff = new FixedBackOff(2000L, 3);
//
//        // 3. 创建错误处理器，将重试耗尽后的恢复逻辑委托给 deadLetterRecoverer
//        DefaultErrorHandler errorHandler = new DefaultErrorHandler(deadLetterRecoverer, fixedBackOff);
//
//        // 4. 配置不重试的异常（如反序列化异常，重试无意义）
//        errorHandler.addNotRetryableExceptions(SerializationException.class);
//
//        // （可选）添加重试监听器，方便日志记录
//        errorHandler.setRetryListeners(
//                (record, ex, deliveryAttempt) -> log.warn(
//                        "消息重试中: 主题={}, 尝试次数={}", record.topic(), deliveryAttempt));
//
//        return errorHandler;
//    }
//
//    /**
//     * Kafka监听器容器工厂 (核心配置)
//     */
//    @Bean
//    public ConcurrentKafkaListenerContainerFactory<String, Object> kafkaListenerContainerFactory() {
//        ConcurrentKafkaListenerContainerFactory<String, Object> factory = new ConcurrentKafkaListenerContainerFactory<>();
//        factory.setConsumerFactory(consumerFactory());
//
//        // 设置并发消费者数量
//        factory.setConcurrency(3);
//
//        // 配置容器属性
//        ContainerProperties containerProperties = factory.getContainerProperties();
//        // 手动立即提交
//        containerProperties.setAckMode(ContainerProperties.AckMode.MANUAL_IMMEDIATE);
//        // poll 超时时间
//        containerProperties.setPollTimeout(3000);
//
//        // 设置错误处理器
//        factory.setCommonErrorHandler(commonErrorHandler());
//
//        // 设置消息过滤器（可选）
//        // factory.setRecordFilterStrategy(record -> record.value().toString().contains("ignore"));
//
//        return factory;
//    }
//
//    /**
//     * 创建 Topic Bean (应用启动时自动创建Topic)
//     *
//     * @return {@link NewTopic }
//     */
//    @Bean
//    public NewTopic myTopic() {
//        // topic名称, 分区数, 副本因子(单节点Kafka副本因子必须为1)
//        return new NewTopic("my-topic", 3, (short) 1);
//    }
//
//    /**
//     * 死信队列
//     *
//     * @return {@link NewTopic }
//     */
//    @Bean
//    public NewTopic deadLetterTopic() {
//        return new NewTopic("dead-letter-topic", 1, (short) 1);
//    }
//
//    /**
//     * 重试模板 (用于程序化重试，如非监听器场景)
//     */
//    @Bean
//    public RetryTemplate retryTemplate() {
//        RetryTemplate retryTemplate = new RetryTemplate();
//
//        // 重试策略：最大重试3次
//        RetryPolicy retryPolicy = new SimpleRetryPolicy(3);
//        retryTemplate.setRetryPolicy(retryPolicy);
//
//        // 退避策略：固定间隔1秒
//        FixedBackOffPolicy backOffPolicy = new FixedBackOffPolicy();
//        backOffPolicy.setBackOffPeriod(1000L);
//        retryTemplate.setBackOffPolicy(backOffPolicy);
//
//        return retryTemplate;
//    }
//}