package com.garden.redis.config;

import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;

/**
 * @author Garden
 * @date: 2024/2/11 12:59
 */
@Configuration
public class RedissonConfig {

    /**
     * redisson客户端
     * @return
     * @throws IOException
     */
    @Bean(destroyMethod = "shutdown")
    public RedissonClient redissonClient() throws IOException {
//        Config config = Config.fromYAML(new ClassPathResource("master-slave-redisson.yaml").getInputStream());
//        Config config = Config.fromYAML(new ClassPathResource("sentinel-redisson.yaml").getInputStream());
//        Config config = Config.fromYAML(new ClassPathResource("cluster-redisson.yaml").getInputStream());
        Config config = Config.fromYAML(new ClassPathResource("standalone-redisson.yaml").getInputStream());
        return Redisson.create(config);
    }

}
