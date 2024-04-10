package com.garden.consumer.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.connection.MessageListener;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.listener.PatternTopic;
import org.springframework.data.redis.listener.RedisMessageListenerContainer;
import org.springframework.data.redis.listener.adapter.MessageListenerAdapter;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

/**
 * @author Garden
 * @date: 2024/4/10 10:33
 */
@Slf4j
@Component
public class RedisMessageQueueConsumer {

    public void onMessage(String message){
        log.info("RedisMessageQueueConsumer received：" + message);
    }

}
