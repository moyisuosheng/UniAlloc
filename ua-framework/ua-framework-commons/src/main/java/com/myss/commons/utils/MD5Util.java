package com.myss.commons.utils;

import com.twmacinta.util.MD5;

import java.nio.charset.StandardCharsets;

/**
 * fast-md5 计算字符串MD5工具类
 */
public class MD5Util {

    /**
     * 计算字符串的MD5值（32位小写）
     *
     * @param str 待计算的字符串（null/空串返回空）
     * @return 32位小写MD5哈希值
     */
    public static String md5(String str) {
        // 空值防护
        if (str == null || str.isEmpty()) {
            return "";
        }
        // 1. 初始化MD5对象
        MD5 md5 = new MD5();
        // 2. 字符串转UTF-8字节数组（强制指定编码，避免平台差异）
        byte[] strBytes = str.getBytes(StandardCharsets.UTF_8);
        // 3. 更新MD5计算（字节数组、偏移量、长度）
        md5.Update(strBytes, 0, strBytes.length);
        // 4. 获取MD5摘要字符串（ 16 字节，128位）
        return md5.asHex();
    }

}