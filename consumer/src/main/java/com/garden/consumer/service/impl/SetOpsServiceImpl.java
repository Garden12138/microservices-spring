package com.garden.consumer.service.impl;

import com.garden.consumer.service.SetOpsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Set;

/**
 * @author Garden
 * @date: 2024/4/8 11:09
 */
@Service
public class SetOpsServiceImpl implements SetOpsService {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Override
    public long addToSet(String key, Object value) {
        return redisTemplate.opsForSet().add(key, value);
    }

    @Override
    public Set<Object> union(String key1, String key2) {
        return redisTemplate.opsForSet().union(key1, key2);
    }

    @Override
    public Set<Object> intersect(String key1, String key2) {
        return redisTemplate.opsForSet().intersect(key1, key2);
    }

    @Override
    public Set<Object> difference(String key1, String key2) {
        return redisTemplate.opsForSet().difference(key1, key2);
    }

}
