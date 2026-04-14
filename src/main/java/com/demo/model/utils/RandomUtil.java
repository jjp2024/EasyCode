package com.demo.model.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RandomUtil {
    private static final Logger logger = LoggerFactory.getLogger(RandomUtil.class);

    public static String randomString(int length) {

        // 返回指定长度随机字符串
        return java.util.UUID.randomUUID().toString().substring(0, length);
    }

    public static int randomInt(int min, int max) {
        // 返回 min 到 max 之间随机整数
        return (int) (Math.random() * (max - min + 1) + min);
    }

    public static String randomUserName() {
        // 比如返回 user_时间戳 或 user_随机数
        return "user_" + DateUtil.currentTimestamp();
    }
}
