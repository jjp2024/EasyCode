package com.demo;

import com.demo.service.Calculator;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import static org.junit.jupiter.api.Assertions.*;

/**
 * 计算器测试类（放在 test 目录）
 */
public class CalculatorTest {
    private static final Logger logger = LoggerFactory.getLogger(CalculatorTest.class);
    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
        logger.info("=== 测试开始：初始化 Calculator 对象 ===");
    }

    @AfterEach
    void tearDown() {
        // 🔹 后续优化方向：真实项目中这里更适合“关闭连接/清理临时数据”
        // 现在保留是为了熟悉 JUnit 生命周期，练习阶段没问题
        calculator = null;
        logger.info("=== 测试结束：清理 Calculator 对象 ===\n");
    }

    // 测试加法
    @Test
    void should_Return2_When_Add1And1() {
        int a = 1, b = 1;
        logger.info("开始执行加法测试，输入参数：a={}, b={}", a, b);

        int actual = calculator.sum(a, b);
        logger.info("加法执行完成，实际结果：{}", actual);

        assertEquals(2, actual, "1+1的结果应该等于2");
        // 🔹 后续优化方向：项目变大后可减少“断言通过”日志，避免太密
        logger.info("✅ 加法断言通过");
    }

    // 测试减法
    @Test
    void should_Return1_When_Subtract1From2() {
        int a = 2, b = 1;
        logger.info("开始执行减法测试，输入参数：a={}, b={}", a, b);

        int actual = calculator.subtract(a, b);
        logger.info("减法执行完成，实际结果：{}", actual);

        assertEquals(1, actual, "2-1的结果应该等于1");
        logger.info("✅ 减法断言通过");
    }

    // 测试乘法
    @Test
    void should_Return6_When_Multiply2And3() {
        int a = 2, b = 3;
        logger.info("开始执行乘法测试，输入参数：a={}, b={}", a, b);

        int actual = calculator.multiply(a, b);
        logger.info("乘法执行完成，实际结果：{}", actual);

        assertEquals(6, actual, "2*3的结果应该等于6");
        logger.info("✅ 乘法断言通过");
    }

    // 测试除法
    @Test
    void should_Return2_When_Divide6By3() {
        int a = 6, b = 3;
        logger.info("开始执行除法测试，输入参数：a={}, b={}", a, b);

        int actual = calculator.divide(a, b);
        logger.info("除法执行完成，实际结果：{}", actual);

        assertEquals(2, actual, "6/3的结果应该等于2");
        logger.info("✅ 除法断言通过");
    }

    // 测试除零异常
    @Test
    void should_ThrowException_When_DivideByZero() {
        int a = 1, b = 0;
        logger.info("开始执行除零异常测试，输入参数：a={}, b={}", a, b);

        assertThrows(IllegalArgumentException.class, () -> calculator.divide(a, b));
        logger.info("✅ 除零异常断言通过");
    }
}