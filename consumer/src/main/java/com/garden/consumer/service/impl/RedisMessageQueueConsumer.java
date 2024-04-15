package com.garden.consumer.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.connection.MessageListener;
import org.springframework.stereotype.Component;

/**
 * @author Garden
 * @date: 2024/4/10 10:33
 */
@Slf4j
@Component
public class RedisMessageQueueConsumer implements MessageListener {

    @Override
    public void onMessage(Message message, byte[] bytes) {
        String msg = new String(message.getBody());
        String channel = new String(message.getChannel());
        log.info("RedisMessageQueueConsumer received：{} from: {}", msg, channel);
    }

}
