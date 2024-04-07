package com.garden.consumer.service;

import java.util.Map;

/**
 * @author Garden
 * @date: 2024/4/7 16:03
 */
public interface LookupTableService {

    Object hget(String key, String item);

    Map<Object, Object> hmget(String key);

    boolean hset(String key, String item, Object value);

    boolean hset(String key, String item, Object value, long time);

    boolean hmset(String key, Map<String, Object> map);

    boolean hmset(String key, Map<String, Object> map, long time);

    void hdel(String key, Object... item);

    boolean hHasKey(String key, String item);

    double hincr(String key, String item, double by);

    double hdecr(String key, String item, double by);

    boolean expire(String key, long time);

}
