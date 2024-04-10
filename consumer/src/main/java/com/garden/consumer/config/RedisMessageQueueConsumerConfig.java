package com.garden.consumer.config;

import com.garden.consumer.service.impl.RedisMessageQueueConsumer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.listener.PatternTopic;
import org.springframework.data.redis.listener.RedisMessageListenerContainer;
import org.springframework.data.redis.listener.adapter.MessageListenerAdapter;

/**
 * @author Garden
 * @date: 2024/4/10 11:35
 */
@Configuration
public class RedisMessageQueueConsumerConfig {

    private static final String REDIS_MESSAGE_QUEUE_TOPIC = "redis-message-queue-topic";

    /**
     * 消息监听适配器
     *
     * @param redisMessageQueueConsumer
     * @return
     */
    @Bean
    public MessageListenerAdapter getMessageListenerAdapter(RedisMessageQueueConsumer redisMessageQueueConsumer) {
        return new MessageListenerAdapter(redisMessageQueueConsumer, "onMessage");
    }

    /**
     * 消息监听容器
     *
     * @param lettuceConnectionFactory
     * @param messageListenerAdapter
     * @return
     */
    @Bean
    public RedisMessageListenerContainer getRedisMessageListenerContainer(LettuceConnectionFactory lettuceConnectionFactory, MessageListenerAdapter messageListenerAdapter) {
        RedisMessageListenerContainer redisMessageListenerContainer = new RedisMessageListenerContainer();
        redisMessageListenerContainer.setConnectionFactory(lettuceConnectionFactory);
        redisMessageListenerContainer.addMessageListener(messageListenerAdapter, new PatternTopic(REDIS_MESSAGE_QUEUE_TOPIC));
        return redisMessageListenerContainer;
    }

}
