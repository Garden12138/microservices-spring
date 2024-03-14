package com.garden.consumer.service.impl;

import com.garden.consumer.entity.SpringCacheDemo;
import com.garden.consumer.service.SpringCacheDemoService;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

/**
 * @author Garden
 * @date: 2024/3/14 15:35
 */
@CacheConfig(cacheNames = "cacheDemo")
@Service
public class SpringCacheDemoServiceImpl implements SpringCacheDemoService {

    @Override
    @CachePut(key = "'id:'+#springCacheDemo.id")
    public SpringCacheDemo save(SpringCacheDemo springCacheDemo) {
        System.out.println("【模拟】mysql保存成功");
        return springCacheDemo;
    }

    @Override
    @Cacheable(key = "'id:'+#id")
    public SpringCacheDemo getById(Long id) {
        SpringCacheDemo springCacheDemo = new SpringCacheDemo();
        springCacheDemo.setId(id);
        springCacheDemo.setName("Garden");
        System.out.println("【模拟】mysql查询成功");
        return springCacheDemo;
    }

    @Override
    @CacheEvict(key = "'id:'+#id")
    public long deleteById(Long id) {
        System.out.println("【模拟】mysql删除成功");
        return id;
    }

}
