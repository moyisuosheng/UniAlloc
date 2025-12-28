package com.myss.component.config;

import com.github.f4b6a3.uuid.UuidCreator;
import org.springframework.stereotype.Component;

import java.nio.ByteBuffer;
import java.util.UUID;

/**
 * UUID7 生成工具类（Spring Boot 组件化，可注入使用）
 */
@Component
public class Uuid7Generator {

    /**
     * 十六进制字符集（小写，避免每次创建）
     */
    private static final char[] HEX_CHAR_LOWER = "0123456789abcdef".toCharArray();

    /**
     * 十六进制字符集（大写）
     */
    private static final char[] HEX_CHAR_UPPER = "0123456789ABCDEF".toCharArray();


    /**
     * 高性能生成无横杠 UUID7（小写）
     */
    public String generateUuid7WithoutHyphen() {
        UUID uuid7 = UuidCreator.getTimeOrderedEpoch();
        return uuidToHex(uuid7, HEX_CHAR_LOWER);
    }

    /**
     * 高性能生成无横杠 UUID7（大写）
     */
    public String generateUuid7WithoutHyphenUpperCase() {
        UUID uuid7 = UuidCreator.getTimeOrderedEpoch();
        return uuidToHex(uuid7, HEX_CHAR_UPPER);
    }

    /**
     * 生成标准 UUID7（基于毫秒时间戳 + 随机数，有序）
     */
    public UUID generateUuid7() {
        return UuidCreator.getTimeOrderedEpoch();
    }

    /**
     * 生成带横线的 UUID7（标准格式）
     */
    public UUID generateUuid7WithHyphen() {
        return UuidCreator.getTimeOrderedEpoch();
    }

    /**
     * 生成标准 UUID7（基于毫秒时间戳 + 随机数，有序）
     */
    public String uuid7() {
        UUID uuid7 = UuidCreator.getTimeOrderedEpoch();
        return uuidToHex(uuid7, HEX_CHAR_LOWER);
    }

    /**
     * 生成带横线的 UUID7 字符串（标准格式）
     */
    public String uuid7WithHyphen() {
        return UuidCreator.getTimeOrderedEpoch()
                .toString();
    }

    /**
     * UUID 转无横杠十六进制字符串（核心：字节数组直接转换）
     */
    private String uuidToHex(UUID uuid, char[] hexChars) {
        // 1. 将 UUID 拆分为高位和低位，写入字节缓冲区
        ByteBuffer buffer = ByteBuffer.allocate(16)
                .putLong(uuid.getMostSignificantBits())
                .putLong(uuid.getLeastSignificantBits());
        byte[] bytes = buffer.array();

        // 2. 字节数组转十六进制字符串（无横杠）
        // UUID 共 16 字节 = 32 位十六进制
        char[] result = new char[32];
        int index = 0;
        for (byte b : bytes) {
            // 高4位
            result[index++] = hexChars[(b >> 4) & 0x0F];
            // 低4位
            result[index++] = hexChars[b & 0x0F];
        }
        return new String(result);
    }
}