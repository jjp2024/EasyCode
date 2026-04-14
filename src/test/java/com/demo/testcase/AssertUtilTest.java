package com.demo.testcase;

import com.demo.assertion.AssertUtil;
import com.demo.base.BaseTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class AssertUtilTest extends BaseTest {

    //正常相等断言通过
    @Test
    public void testassertEquals() {
        AssertUtil.assertEquals("123", "123", "字符串相等");
    }

    //非空断言通过
    @Test
    public void testassertNotNull() {
        AssertUtil.assertNotNull("123", "字符串不为空");
    }

    //正常相等断言失败
    @Test
    public void testassertEqualsFail() {
        try {
            AssertUtil.assertEquals("123", "456", "字符串不相等");
            Assertions.fail("预期抛出 AssertionError，但未抛出");
        } catch (AssertionError e) {
            // 预期抛出异常，测试通过
            Assertions.assertEquals("字符串不相等", e.getMessage());
        }
    }


}
