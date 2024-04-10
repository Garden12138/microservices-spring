package com.garden.consumer.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

/**
 * @author Garden
 * @date: 2024/4/10 10:20
 */
@Component
public class RedisMessageQueueProducer {

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    public void sendMessageByPub(String topic, String message) {
        stringRedisTemplate.convertAndSend(topic, message);
    }

}
