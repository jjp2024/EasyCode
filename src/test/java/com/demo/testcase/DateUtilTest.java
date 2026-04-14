package com.demo.testcase;
import com.demo.model.utils.DateUtil;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DateUtilTest {
    private static final Logger logger = LoggerFactory.getLogger(DateUtilTest.class);

    //当前时间字符串不为空
    @Test
    public void testNow() {
        String now = DateUtil.now();
        logger.info("当前时间字符串: {}", now);
        Assertions.assertNotNull(now);
    }

    //时间戳不为0
    @Test
    public void testCurrentTimestamp() {
        long timestamp = DateUtil.currentTimestamp();
        logger.info("当前时间戳: {}", timestamp);
        Assertions.assertNotEquals(0, timestamp);
    }

    //指定格式输出结果长度符合预期
    @Test
    public void testFormatNow() {
        String formatted = DateUtil.formatNow("yyyy-MM-dd HH:mm:ss");
        logger.info("格式化后的时间字符串: {}", formatted);
        Assertions.assertEquals(19, formatted.length());

    }
}
