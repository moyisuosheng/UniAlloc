package com.myss.mybatis.plus.util;

import com.myss.commons.utils.MD5Util;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class MD5Test {

    /**
     * 测试验证
     *
     * @param args args
     */
    public static void main(String[] args) {
        String testStr = "hello world";
        String md5Result = MD5Util.md5(testStr);
        // 预期输出（小写）：5eb63bbbe01eeed093cb22bb8f5acdc3
        log.info("MD5({}) = {}", testStr, md5Result);
    }

}
