package com.demo.testcase;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.demo.model.Player;
import com.demo.model.utils.JsonUtil;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


public class JsonUtilTest  {

    static final Logger logger = LoggerFactory.getLogger(JsonUtilTest.class);

    @Test
    public void testReadPlayerJson() {
        logger.info("开始读取 JSON 文件: testdata/player.json");

        Player player = JsonUtil.readJsonFile("testdata/player.json", Player.class);

        logger.info("读取到的 Player 对象: {}", player);

        Assertions.assertNotNull(player);
        Assertions.assertEquals("player01", player.getUserName());
        Assertions.assertEquals(10, player.getLevel());
        Assertions.assertEquals(500, player.getGold());

        logger.info("JSON 读取断言通过");
    }



    @Test
    public void testObjectToJsonString() {
        Player player = new Player();
        player.setUserName("player02");
        player.setLevel(20);
        player.setGold(1000);

        String json = JsonUtil.toJsonString(player);

        logger.info("对象转 JSON 结果: {}", json);

        Assertions.assertNotNull(json);
        Assertions.assertTrue(json.contains("player02"));
        Assertions.assertTrue(json.contains("20"));
        Assertions.assertTrue(json.contains("1000"));

        logger.info("对象转 JSON 断言通过");
    }
}
