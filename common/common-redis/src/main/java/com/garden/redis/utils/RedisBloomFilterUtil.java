package com.garden.redis.utils;

import com.google.common.base.Preconditions;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

/**
 * @author Garden
 * @date: 2024/1/19 10:42
 */
@Slf4j
@Service
public class RedisBloomFilterUtil {

    @Autowired
    private RedisTemplate redisTemplate;

    /**
     * 根据指定的布隆过滤器添加值
     */
    public <T> void addByBloomFilter(RedisBloomFilterHelper<T> redisBloomFilterHelper, String key, T value) {
        Preconditions.checkArgument(redisBloomFilterHelper != null, "redisBloomFilterHelper不能为空");
        int[] offset = redisBloomFilterHelper.murmurHashOffset(value);
        for (int i : offset) {
            log.info("布隆过滤器-{}，添加值：{}", key, value);
            redisTemplate.opsForValue().setBit(key, i, true);
        }
    }

    /**
     * 根据指定的布隆过滤器判断值是否存在
     */
    public <T> boolean includeByBloomFilter(RedisBloomFilterHelper<T> redisBloomFilterHelper, String key, T value) {
        Preconditions.checkArgument(redisBloomFilterHelper != null, "redisBloomFilterHelper不能为空");
        int[] offset = redisBloomFilterHelper.murmurHashOffset(value);
        for (int i : offset) {
            if (!redisTemplate.opsForValue().getBit(key, i)) {
                return false;
            }
        }
        return true;
    }

}
