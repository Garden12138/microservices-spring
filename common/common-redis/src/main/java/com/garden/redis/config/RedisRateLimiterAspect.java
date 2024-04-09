package com.garden.redis.config;

import com.garden.redis.annotation.RedisRateLimiter;
import com.garden.redis.utils.RedisRateLimiterUtil;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;

import javax.servlet.http.HttpServletRequest;
import java.lang.reflect.Method;

/**
 * @author Garden
 * @date: 2024/4/9 10:54
 */
@Slf4j
@Aspect
@Configuration
public class RedisRateLimiterAspect {

    @Autowired
    private RedisRateLimiterUtil redisRateLimiterUtil;

    @Before("@annotation(com.garden.redis.annotation.RedisRateLimiter)")
    public void handle(JoinPoint point) {
        Method method = ((MethodSignature) point.getSignature()).getMethod();
        RedisRateLimiter redisRateLimiter = method.getAnnotation(RedisRateLimiter.class);
        String limitType = redisRateLimiter.limitType();
        String keyPrefix = redisRateLimiter.keyPrefix();
        int count = redisRateLimiter.count();
        int time = redisRateLimiter.time();
        String key = buildKey(limitType, keyPrefix, point);
        boolean limitResult = redisRateLimiterUtil.limit(key, count, time);
        if (limitResult) {
            throw new RuntimeException("访问太频繁！");
        }
    }

    private String buildKey(String limitType, String keyPrefix, JoinPoint point) {
        StringBuffer sb = new StringBuffer(keyPrefix);
        if ("method".equals(limitType)) {
            // method
            Method method = ((MethodSignature) point.getSignature()).getMethod();
            Class<?> targetClass = method.getDeclaringClass();
            sb.append(targetClass.getName()).append(".").append(method.getName());
        } else {
            // api
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            HttpServletRequest request = (HttpServletRequest) requestAttributes.resolveReference(RequestAttributes.REFERENCE_REQUEST);
            sb.append(request.getRemoteAddr()).append(request.getRequestURI());
        }
        return sb.toString();
    }

}
