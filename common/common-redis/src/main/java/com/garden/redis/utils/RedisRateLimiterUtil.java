package com.garden.redis.utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.data.redis.core.script.RedisScript;
import org.springframework.stereotype.Component;

import java.util.Arrays;

/**
 * @author Garden
 * @date: 2024/4/9 10:30
 */
@Slf4j
@Component
public class RedisRateLimiterUtil {

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    private static final String RATE_LIMITER_LUA_SCRIPT =
            "local key = KEYS[1]; " +
                    "local count = tonumber(ARGV[1]); " +
                    "local time = tonumber(ARGV[2]); " +
                    "local current = redis.call('get', key); " +
                    "if current and tonumber(current) >= count then " +
                    "    return true; " +
                    "end; " +
                    "current = redis.call('incr', key); " +
                    "if tonumber(current) == 1 then " +
                    "    redis.call('expire', key, time); " +
                    "end; " +
                    "return false; ";


    /**
     * 限流
     *
     * @param key
     * @param count
     * @param time
     * @return
     */
    public boolean limit(String key, int count, int time) {
        try {
            String[] keys = {key};
            String[] args = {String.valueOf(count), String.valueOf(time)};
            RedisScript<Boolean> script = new DefaultRedisScript<>(RATE_LIMITER_LUA_SCRIPT, Boolean.class);
            Boolean result = redisTemplate.execute(script, Arrays.asList(keys), args);
            return result != null && result;
        } catch (Exception e) {
            log.error("limit occurred an exception: {}, key : {}", e.getMessage(), key);
            return true;
        }
    }

}
