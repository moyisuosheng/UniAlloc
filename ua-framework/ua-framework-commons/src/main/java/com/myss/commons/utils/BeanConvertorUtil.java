package com.myss.commons.utils;

import com.google.common.base.Joiner;
import com.google.common.base.Splitter;
import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Bean 转换器工具
 */
public final class BeanConvertorUtil {

    /**
     * 转换器实用程序
     */
    private BeanConvertorUtil() {
        throw new IllegalStateException("BeanConvertorUtil class");
    }

    /**
     * 长列表到字符串
     *
     * @param longList 长列表
     * @return {@link String }
     */
    public static String longListToString(List<Long> longList) {
        if (null == longList) {
            return null;
        }
        return Joiner.on(",")
                .join(longList.stream()
                        .sorted()
                        .map(String::valueOf)
                        .collect(Collectors.toList()));
    }

    /**
     * 长列表到字符串
     *
     * @param list 长列表
     * @return {@link String }
     */
    public static String stringListToString(List<String> list) {
        if (null == list) {
            return null;
        }
        return Joiner.on(",")
                .join(list.stream()
                        .sorted()
                        .map(String::valueOf)
                        .collect(Collectors.toList()));
    }

    /**
     * 字符串到长列表
     *
     * @param str str
     * @return {@link List }<{@link Long }>
     */
    public static List<Long> stringToLongList(String str) {
        if (StringUtils.isEmpty(str)) {
            return Collections.emptyList();
        }
        return Splitter.on(',')
                // 可选：修剪每个结果字符串的前后空白
                .trimResults()
                // 可选：忽略空字符串
                .omitEmptyStrings()
                .splitToList(str)
                .stream()
                .map(Long::valueOf)
                .collect(Collectors.toList());
    }

    /**
     * 字符串到长列表
     *
     * @param str str
     * @return {@link List }<{@link Long }>
     */
    public static List<String> stringToStringList(String str) {
        if (StringUtils.isEmpty(str)) {
            return Collections.emptyList();
        }
        return Splitter.on(',')
                // 可选：修剪每个结果字符串的前后空白
                .trimResults()
                // 可选：忽略空字符串
                .omitEmptyStrings()
                .splitToList(str);
    }

    /**
     * 将 Integer 转为 String
     *
     * @param value 值
     * @return {@link String }
     */
    public static String intToString(Integer value) {
        return null == value ? "" : String.valueOf(value);
    }

    /**
     * 将 BigDecimal 转为 String
     *
     * @param value 值
     * @return {@link String }
     */
    public static String bigDecimalToString(BigDecimal value) {
        return null == value ? "" : value.toPlainString();
    }

}
