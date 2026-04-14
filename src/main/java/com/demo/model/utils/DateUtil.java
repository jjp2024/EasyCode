package com.demo.model.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateUtil {

    public static String now() {
        // 返回当前时间字符串
        return DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").format(LocalDateTime.now());
    }

    public static long currentTimestamp() {
        // 返回时间戳
        return System.currentTimeMillis();
    }

    public static String formatNow(String pattern) {
        // 按 pattern 返回格式化后的当前时间
        return DateTimeFormatter.ofPattern(pattern).format(LocalDateTime.now());
    }
}
