package com.demo.testcase;
import com.demo.model.utils.RandomUtil;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RandomUtilTest {
    private static final Logger logger = LoggerFactory.getLogger(RandomUtilTest.class);
    //生成字符串长度是否正确
    @Test
    public void testRandomStringLength() {
        String randomString = RandomUtil.randomString(10);
        Assertions.assertEquals(10, randomString.length());
        logger.info("随机字符串生成成功：{}", randomString);
    }

    //随机数是否在范围内
    @Test
    public void testRandomIntRange() {
        int randomInt = RandomUtil.randomInt(1, 100);
        Assertions.assertTrue(randomInt >= 1 && randomInt <= 100);
        logger.info("随机数生成成功：{}", randomInt);
    }

    //随机用户名是否不为空
    @Test
    public void testRandomUserName() {
        String randomUserName = RandomUtil.randomUserName();
        Assertions.assertNotNull(randomUserName);
        Assertions.assertTrue(randomUserName.startsWith("user_"));
        Assertions.assertTrue(randomUserName.length() > 5);
        Assertions.assertTrue(randomUserName.length() < 20);
        logger.info("随机用户名生成成功：{}", randomUserName);
    }


}
