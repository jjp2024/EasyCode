package com.demo.testcase;

import com.demo.config.ConfigUtil;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ConfigUtilTest {

    @Test
    public void testGetEnv() {
        String env = ConfigUtil.getString("env");
        Assertions.assertEquals("test", env);
    }

    @Test
    public void testGetBaseUrl() {
        String baseUrl = ConfigUtil.getString("baseUrl");
        Assertions.assertEquals("http://localhost:8080", baseUrl);
    }

    @Test
    public void testGetTimeout() {
        int timeout = ConfigUtil.getInt("timeout");
        Assertions.assertEquals(5000, timeout);
    }

    @Test
    public void testGetUserName() {
        String userName = ConfigUtil.getString("userName");
        Assertions.assertEquals("admin", userName);
    }

    @Test
    public void testGetPassword() {
        String password = ConfigUtil.getString("password");
        Assertions.assertEquals("123456", password);
    }

}
