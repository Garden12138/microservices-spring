package com.garden.redis.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * @author Garden
 * @date: 2024/4/14 15:20
 */
@EnableConfigurationProperties
@Configuration
@ConfigurationProperties(prefix = "garden.redis.mq")
@Data
public class GardenRedisMqStreamsProperties {

    private List<RedisMqStream> streams;

    @Data
    public static class RedisMqStream {
        private String keyName;
        private List<RedisMqGroup> groups;
    }

    @Data
    public static class RedisMqGroup {
        private String groupName;
        private List<RedisMqConsumers> consumers;
    }

    @Data
    public static class RedisMqConsumers {
        private String consumerName;
        private String listenerClass;
    }

}
