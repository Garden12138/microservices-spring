package com.garden.consumer.service;

import com.garden.consumer.entity.SpringCacheDemo;

/**
 * @author Garden
 * @date: 2024/3/14 15:23
 */
public interface SpringCacheDemoService {

    SpringCacheDemo save(SpringCacheDemo springCacheDemo);

    SpringCacheDemo getById(Long id);

    long deleteById(Long id);

}
