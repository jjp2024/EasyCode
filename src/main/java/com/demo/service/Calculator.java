package com.demo.service; // 🔹 必须加 package 声明

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 计算器业务类（独立文件，放在 main 目录）
 */
public class Calculator {
    private static final Logger logger = LoggerFactory.getLogger(Calculator.class);

    // 加法
    public int sum(int a, int b) {
        return a + b;
    }

    // 减法
    public int subtract(int a, int b) {
        return a - b;
    }

    // 乘法
    public int multiply(int a, int b) {
        return a * b;
    }

    // 除法（异常处理）
    public int divide(int a, int b) {
        if (b == 0) {
            logger.error("除法运算失败：除数为0，输入参数：a={}, b={}", a, b);
            throw new IllegalArgumentException("除数不能为0");
        }
        return a / b;
    }
}