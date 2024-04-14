package com.garden.consumer.listener;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

/**
 * @author Garden
 * @date: 2024/4/14 22:20
 */
@Slf4j
@Component
@EnableScheduling
public class RedisListConsumer1 {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    private static final String REDIS_MESSAGE_QUEUE_TOPIC = "redis-message-queue-topic";

    // 每隔5秒执行一次
    @Scheduled(fixedDelay = 5000)
    public void onMessage() {
        // 向右弹出元素，阻塞3s，并生成备份
        Object message = redisTemplate.opsForList()
                .rightPopAndLeftPush(REDIS_MESSAGE_QUEUE_TOPIC, REDIS_MESSAGE_QUEUE_TOPIC.concat(":bak"), 3, TimeUnit.SECONDS);
        // 模拟业务逻辑实现
        log.info("message: {}", message);
    }

}
