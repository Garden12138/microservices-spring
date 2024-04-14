package com.garden.redis.config;

import com.garden.redis.properties.GardenRedisMqStreamsProperties;
import com.garden.redis.utils.RedisStreamUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.connection.stream.Consumer;
import org.springframework.data.redis.connection.stream.MapRecord;
import org.springframework.data.redis.connection.stream.ReadOffset;
import org.springframework.data.redis.connection.stream.StreamOffset;
import org.springframework.data.redis.stream.StreamListener;
import org.springframework.data.redis.stream.StreamMessageListenerContainer;
import org.springframework.data.redis.stream.Subscription;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * @author Garden
 * @date: 2024/4/14 16:03
 */
@Component
public class RedisMqStreamConfig {

    @Autowired
    private RedisStreamUtil redisStreamUtil;
    @Autowired
    private GardenRedisMqStreamsProperties gardenRedisMqStreamsProperties;
    @Autowired
    public ThreadPoolTaskExecutor executor;


    @Bean
    public List<Subscription> subscription(LettuceConnectionFactory factory) throws ClassNotFoundException, InstantiationException, IllegalAccessException {

        List<Subscription> resultList = new ArrayList<>();

        // 配置Stream监听容器选项
        StreamMessageListenerContainer.StreamMessageListenerContainerOptions<String, MapRecord<String, String, String>> options =
                StreamMessageListenerContainer
                        .StreamMessageListenerContainerOptions
                        .builder()
                        .batchSize(5)
                        .executor(executor)
                        .pollTimeout(Duration.ofSeconds(1))
                        .build();
        // 创建Stream监听容器
        StreamMessageListenerContainer<String, MapRecord<String, String, String>> listenerContainer =
                StreamMessageListenerContainer.create(factory, options);
        // 遍历RedisMqStream
        for (GardenRedisMqStreamsProperties.RedisMqStream redisMqStream : gardenRedisMqStreamsProperties.getStreams()) {
            String keyName = redisMqStream.getKeyName();
            List<GardenRedisMqStreamsProperties.RedisMqGroup> groups = redisMqStream.getGroups();
            // 初始化Stream，创建Stream并创建对应的消费组
            for (GardenRedisMqStreamsProperties.RedisMqGroup group : groups) {
                initStream(keyName, group.getGroupName());
                // 遍历每个消费者配置,动态创建监听器实例并订阅
                for (GardenRedisMqStreamsProperties.RedisMqConsumers redisMqConsumers : group.getConsumers()) {
                    Consumer consumer = Consumer.from(group.getGroupName(), redisMqConsumers.getConsumerName());
                    String listenerClass = redisMqConsumers.getListenerClass();
                    StreamListener listener = (StreamListener) Class.forName(listenerClass).newInstance();
                    Subscription subscription = listenerContainer.receiveAutoAck(consumer,
                            StreamOffset.create(keyName, ReadOffset.lastConsumed()), listener);
                    resultList.add(subscription);
                }
            }
            // 启动监听容器
            listenerContainer.start();
        }

        return resultList;
    }

    /**
     * 初始化Stream，如果不存在，则创建Stream和对应的消费组
     *
     * @param key   Stream的键名
     * @param group 消费组的名称
     */
    private void initStream(String key, String group) {
        boolean hasKey = redisStreamUtil.hasKey(key);
        if (!hasKey) {
            // 如果Stream不存在，则创建Stream、添加初始数据和创建消费组
            Map<String, Object> map = Collections.singletonMap("key", "value");
            String result = redisStreamUtil.addMap(key, map);
            redisStreamUtil.createGroup(key, group);
            redisStreamUtil.del(key, result);
        }
    }


}
