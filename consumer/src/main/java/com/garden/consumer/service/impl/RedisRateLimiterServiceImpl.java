package com.garden.consumer.service.impl;

import com.garden.consumer.service.RedisRateLimiterService;
import com.garden.redis.annotation.RedisRateLimiter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @author Garden
 * @date: 2024/4/9 15:08
 */
@Slf4j
@Service
public class RedisRateLimiterServiceImpl implements RedisRateLimiterService {

    @RedisRateLimiter(time = 120, count = 50, limitType = "method")
    @Override
    public void doMethod() {
        log.info("RedisRateLimiterService.doMethod running...");
    }

}
