package com.demo.base;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class BaseTest   {

    protected Logger logger= LoggerFactory.getLogger(getClass());

    @BeforeEach
    public void before(TestInfo testInfo) {
        logger.info("开始执行测试用例：{}", testInfo.getDisplayName());
        setup();
    }

    @AfterEach
    public void after(TestInfo testInfo) {
        logger.info("测试用例执行完毕：{}", testInfo.getDisplayName());
    }

    protected void setup() {
        // 测试用例初始化
        logger.info("测试用例初始化");
        
        // 读取 application.properties 中的环境配置
        Properties props = new Properties();
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("application.properties") ){
            if (is != null){
                props.load(is);
                String env = props.getProperty("env", "unknown");
                logger.info("当前运行环境：{}", env);
            }else {
                logger.warn("未找到 application.properties 文件");
            }
        } catch (IOException e) {
            logger.warn("无法读取 application.properties 文件", e);
        }
    }
}
