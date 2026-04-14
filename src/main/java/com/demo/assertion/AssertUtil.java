package com.demo.assertion;

public class AssertUtil {
    public static void assertEquals(String actual, String expected, String message) {
        // 封装字符串断言
        if (!actual.equals(expected)) {
            throw new AssertionError(message);
        }
    }

    public static void assertNotNull(Object obj, String message) {
        // 封装非空断言
        if (obj == null) {
            throw new AssertionError(message);
        }
    }
}
