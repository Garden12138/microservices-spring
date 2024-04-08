package com.garden.consumer.service;

import java.util.Set;

/**
 * @author Garden
 * @date: 2024/4/8 11:08
 */
public interface SetOpsService {

    long addToSet(String key, Object value);

    Set<Object> union(String key1, String key2);

    Set<Object> intersect(String key1, String key2);

    Set<Object> difference(String key1, String key2);

}
