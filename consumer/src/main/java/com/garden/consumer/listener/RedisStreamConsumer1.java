package com.garden.consumer.listener;

import com.garden.consumer.ConsumerApplication;
import com.garden.redis.utils.RedisStreamUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.connection.stream.MapRecord;
import org.springframework.data.redis.connection.stream.RecordId;
import org.springframework.data.redis.stream.StreamListener;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * @author Garden
 * @date: 2024/4/14 16:14
 */
@Slf4j
@Component
public class RedisStreamConsumer1 implements StreamListener<String, MapRecord<String, String, String>> {

    @Override
    public void onMessage(MapRecord<String, String, String> message) {
        try {
            RedisStreamUtil redisStreamUtil = ConsumerApplication.ac.getBean(RedisStreamUtil.class);
            String streamKey = message.getStream();
            RecordId recordId = message.getId();
            Map<String, String> msg = message.getValue();
            // 模拟业务逻辑实现
            log.info("RedisStreamConsumer1 stream: {}, messageId: {}, message: {}", streamKey, recordId, msg);
            redisStreamUtil.ack(streamKey, "group_consumers_1", recordId.getValue());
            redisStreamUtil.del(streamKey, recordId.getValue());
        } catch (Exception e) {
            log.error("RedisStreamConsumer1 deal message occur exception: {}", e.getMessage());
        }
    }

}
