package com.garden.consumer.service.impl;

import com.alibaba.fastjson.JSON;
import com.garden.redis.utils.RedisStreamUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * @author Garden
 * @date: 2024/4/10 10:20
 */
@Component
public class RedisMessageQueueProducer {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    @Autowired
    private RedisStreamUtil redisStreamUtil;

    public void sendMessageByList(String topic, String message) {
        Map<String, Object> msg = new HashMap<>();
        msg.put("message", message);
        msg.put("createTime", new Date());
        redisTemplate.opsForList().leftPush(topic, msg);
    }

    public void sendMessageByPub(String topic, String message) {
        Map<String, Object> msg = new HashMap<>();
        msg.put("message", message);
        msg.put("createTime", new Date());
        stringRedisTemplate.convertAndSend(topic, JSON.toJSONString(msg));
    }

    public void sendMessageByStream(String topic, String message) {
        Map<String, Object> msg = new HashMap<>();
        msg.put("message", message);
        msg.put("createTime", new Date());
        redisStreamUtil.addMap(topic, msg);
    }

}
