package com.demo.testcase;

import com.demo.config.ConfigUtil;
import com.demo.service.LoginService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;



public class LoginServiceTest {
    private static final Logger logger = LoggerFactory.getLogger(LoginServiceTest.class);
    private LoginService loginService;

    @BeforeEach
    public void setUp() {
        loginService = new LoginService();
        logger.info("初始化 LoginService");
    }

    //场景 1：登录成功
    @Test
    public void testLoginSuccess() {
        String username = ConfigUtil.getString("userName");
        String password = ConfigUtil.getString("password");
        logger.info("开始执行登录成功测试，userName={}", username);
        String actual = loginService.login(username, password);
        logger.info("登录结果：{}", actual);
        Assertions.assertEquals("登录成功", actual);
        logger.info("登录成功测试断言通过");
    }

    //场景 2：用户名为空
    @Test
    public void testUsernameIsEmpty() {
        //用户名：""
        String username = "";
        //密码：123456
        String password = ConfigUtil.getString("password");
        //预期：用户名不能为空
        logger.info("开始执行用户名为空测试，userName={}", username);
        String actual = loginService.login(username, password);
        logger.info("登录结果：{}", actual);
        Assertions.assertEquals("用户名不能为空", actual);
        logger.info("用户名为空测试断言通过");
    }

    //场景 3：密码为空
    @Test
    public void testPasswordIsEmpty() {
        //用户名：admin
        String username = ConfigUtil.getString("userName");
        //密码：""
        String password = "";
        //预期：密码不能为空
        logger.info("开始执行密码为空测试，userName={}", username);
        String actual = loginService.login(username, password);
        //断言：actual 等于 expected
        logger.info("登录结果：{}", actual);
        Assertions.assertEquals("密码不能为空", actual);
        logger.info("密码为空测试断言通过");
    }

    //场景 4：用户名或密码错误
    @Test
    public void testUsernameOrPasswordError() {
        //用户名：错误的用户名
        String username = "wronguser";
        //密码：错误的密码
        String password = "wrongpassword";
        //预期：用户名或密码错误
        logger.info("开始执行用户名或密码错误测试，userName={}", username);
        String actual = loginService.login(username, password);
        //断言：
        logger.info("登录结果：{}", actual);
        Assertions.assertEquals("用户名或密码错误", actual);
        logger.info("用户名或密码错误测试断言通过");
    }
}
