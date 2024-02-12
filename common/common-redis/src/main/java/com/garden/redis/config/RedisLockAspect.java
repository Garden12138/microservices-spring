package com.garden.redis.config;

import com.garden.redis.annotation.RedisLock;
import com.garden.redis.utils.RedisDistributedLockUtil;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.StringUtils;

import java.lang.reflect.Method;
import java.util.Arrays;

/**
 * @author Garden
 * @date: 2024/2/1 16:52
 */
@Slf4j
@Aspect
@Configuration
public class RedisLockAspect {

    @Autowired
    private RedisDistributedLockUtil redisDistributedLockUtil;


    /**
     * 环绕redis单机版锁切面
     *
     * @param pjp
     * @return
     * @throws Throwable
     */
    @Around("@annotation(com.garden.redis.annotation.RedisLock)")
    public Object aroundRedisLock(ProceedingJoinPoint pjp) throws Throwable {
        Method method = ((MethodSignature) pjp.getSignature()).getMethod();
        RedisLock redisLock = method.getAnnotation(RedisLock.class);
        String key = redisLock.value();
        if (StringUtils.isEmpty(key)) {
            Object[] args = pjp.getArgs();
            key = Arrays.toString(args);
        }
        String model = redisLock.model();
        // 创建锁
        boolean lock = "distributed".equals(model)
                ? redisDistributedLockUtil.distributedLock(key, redisLock.expireMills(), redisLock.retryTimes(), redisLock.retryDurationMills())
                : redisDistributedLockUtil.singleLock(key, redisLock.expireMills(), redisLock.retryTimes(), redisLock.retryDurationMills());
        if (!lock) {
            log.error("get lock failed, key: {}", key);
            return null;
        }
        // 执行方法后释放锁
        log.info("get lock success, key: {}", key);
        try {
            return pjp.proceed();
        } catch (Exception e) {
            log.error("execute locked method occurred an exception: {}, key: {}", e.getMessage(), key);
        } finally {
            boolean releaseResult = "distributed".equals(model)
                    ? redisDistributedLockUtil.distributedUnLock(key)
                    : redisDistributedLockUtil.singleUnlock(key);
            log.info("release lock success: {}, key: {}", releaseResult, key);
        }
        return null;
    }

}
