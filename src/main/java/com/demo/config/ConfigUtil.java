package com.demo.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigUtil {

    private static final Properties properties = new Properties();

    static {
        try (InputStream inputStream = ConfigUtil.class.getClassLoader()
                .getResourceAsStream("application.properties")) {

            if (inputStream == null) {
                throw new RuntimeException("未找到配置文件: application.properties");
            }

            properties.load(inputStream);
        } catch (IOException e) {
            throw new RuntimeException("读取配置文件失败", e);
        }
    }

    public static String getString(String key, String defaultValue){
        return properties.getProperty(key, defaultValue);
    };

    public static String getString(String key) {
        return properties.getProperty(key);
    }

    public static int getInt(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("未找到配置项: " + key);
        }
        return Integer.parseInt(value);
    }
}