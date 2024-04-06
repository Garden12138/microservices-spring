package com.garden.consumer.service.impl;

import com.garden.consumer.service.CounterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

/**
 * @author Garden
 * @date: 2024/4/6 22:32
 */
@Service
public class CounterServiceImpl implements CounterService {

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    @Override
    public long increment(String key) {
        return stringRedisTemplate.opsForValue().increment(key, 1);
    }

    @Override
    public long getCount(String key) {
        return stringRedisTemplate.opsForValue().get(key) == null ? 0 : Long.parseLong(stringRedisTemplate.opsForValue().get(key));
    }

    @Override
    public void reset(String key) {
        stringRedisTemplate.delete(key);
    }

}
