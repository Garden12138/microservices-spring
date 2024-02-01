package com.garden.redis.utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.data.redis.core.script.RedisScript;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.UUID;

/**
 * @author Garden
 * @date: 2024/2/1 11:08
 */
@Slf4j
@Component
public class RedisDistributedLockUtil {

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    /**
     * 使用ThreadLocal记录锁的唯一标识
     */
    private static final ThreadLocal<String> LOCK_FLAG = new ThreadLocal<>();

    /**
     * 创建锁的Lua脚本
     */
    private static final String LOCK_LUA_SCRIPT =
            "if redis.call('setnx', KEYS[1], ARGV[1]) == 1 then " +
                    "redis.call('pexpire', KEYS[1], ARGV[2]); " +
                    "return true; " +
                    "else return false; " +
                    "end";

    /**
     * 释放锁的Lua脚本
     */
    private static final String UNLOCK_LUA_SCRIPT =
            "if redis.call('get', KEYS[1]) == ARGV[1] then " +
                    "redis.call('del', KEYS[1]); " +
                    "return true; " +
                    "else return false; " +
                    "end";

    /**
     * 单机版创建锁
     *
     * @param key
     * @param expire
     * @return
     */
    public boolean singleLock(String key, long expire) {
        String uuid = UUID.randomUUID().toString();
        try {
            String[] keys = {key};
            String[] args = {uuid, String.valueOf(expire)};
            RedisScript<Boolean> script = new DefaultRedisScript<>(LOCK_LUA_SCRIPT, Boolean.class);
            LOCK_FLAG.set(uuid);
            Boolean result = redisTemplate.execute(script, Arrays.asList(keys), args);
            return result != null && result;
        } catch (Exception e) {
            log.error("singleLock occurred an exception: {}, key : {}", e.getMessage(), key);
            LOCK_FLAG.remove();
        }
        return false;
    }

    /**
     * 单机版创建锁，支持重试
     *
     * @param key           key
     * @param expire        失效时间
     * @param retryTimes    重试次数
     * @param retryDuration 重试间隔
     * @return
     */
    public boolean singleLock(String key, long expire, int retryTimes, long retryDuration) {
        boolean result = singleLock(key, expire);
        while (!(result) && retryTimes-- > 0) {
            try {
                log.info("singleLock failed, key {} retryTimes {} retrying...", key, retryTimes);
                Thread.sleep(retryDuration);
            } catch (Exception e) {
                log.error("singleLock retry occurred an exception: {}, key: {}", e.getMessage(), key);
                return false;
            }
            result = singleLock(key, expire);
        }
        return result;
    }

    /**
     * 单机版释放锁
     *
     * @param key
     * @return
     */
    public boolean singleUnlock(String key) {
        boolean success = false;
        try {
            String[] keys = {key};
            String[] args = {LOCK_FLAG.get()};
            RedisScript<Boolean> script = new DefaultRedisScript<>(UNLOCK_LUA_SCRIPT, Boolean.class);
            Boolean result = redisTemplate.execute(script, Arrays.asList(keys), args);
            return result != null && result;
        } catch (Exception e) {
            log.error("release single lock occurred an exception: {}, key: {}", e.getMessage(), key);
        } finally {
            if (success) {
                LOCK_FLAG.remove();
            }
        }
        return success;
    }


}
