package com.garden.redis.config;

import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.CachingConfigurerSupport;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.StringRedisSerializer;

import java.time.Duration;

/**
 * @author Garden
 * @date: 2024/3/14 15:04
 */
@Configuration
@EnableCaching
public class SpringCacheRedisConfig extends CachingConfigurerSupport {

    /**
     * 缓存管理器：指定使用那种缓存的具体实现，方式一
     *
     * 只有CacheManger才能扫描到cacheable注解
     * Value使用Jackson工具序列化
     */
    @Bean
    public CacheManager cacheManager(RedisConnectionFactory connectionFactory) {
        RedisCacheManager cacheManager = RedisCacheManager.RedisCacheManagerBuilder
                .fromConnectionFactory(connectionFactory) //设置Redis连接工厂
                .cacheDefaults(getCacheConfigurationWithTtl(Duration.ofHours(1))) //设置缓存配置
                .transactionAware() //设置同步修改或删除put/evict
                //设置不同cacheName不同的过期时间
                //.withCacheConfiguration("app:",getCacheConfigurationWithTtl(Duration.ofHours(5)))
                //.withCacheConfiguration("user:",getCacheConfigurationWithTtl(Duration.ofHours(2)))
                .build();
        return cacheManager;
    }

    private RedisCacheConfiguration getCacheConfigurationWithTtl(Duration duration) {
        return RedisCacheConfiguration
                .defaultCacheConfig()
                .serializeKeysWith(RedisSerializationContext.SerializationPair.fromSerializer(new StringRedisSerializer())) //设置key的序列化为String
                .serializeValuesWith(RedisSerializationContext.SerializationPair.fromSerializer(new GenericJackson2JsonRedisSerializer())) //设置value的序列化为JSON
                .computePrefixWith(name -> name + ":") //覆盖默认的构造key，默认构造的key包含两个冒号
                .disableCachingNullValues() //设置不返回null
                .entryTtl(duration); //设置缓存过期时间
    }

}
