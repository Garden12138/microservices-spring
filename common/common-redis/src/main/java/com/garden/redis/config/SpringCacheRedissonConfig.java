package com.garden.redis.config;

import org.redisson.api.RedissonClient;
import org.redisson.spring.cache.RedissonSpringCacheManager;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.CachingConfigurerSupport;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author Garden
 * @date: 2024/3/15 14:58
 */
@Configuration
@EnableCaching
public class SpringCacheRedissonConfig extends CachingConfigurerSupport {

    @Bean
    public CacheManager cacheManager(RedissonClient redissonClient) {
        RedissonSpringCacheManager cacheManager = new RedissonSpringCacheManager(redissonClient);
        return cacheManager;
    }

}
