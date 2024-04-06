package com.garden.consumer.service;

/**
 * @author Garden
 * @date: 2024/4/6 22:31
 */
public interface CounterService {

    long increment(String key);

    long getCount(String key);

    void reset(String key);

}
