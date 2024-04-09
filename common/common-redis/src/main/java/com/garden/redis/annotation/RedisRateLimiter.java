package com.garden.redis.annotation;

import java.lang.annotation.*;

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Inherited
public @interface RedisRateLimiter {

    /**
     * key前缀
     */
    String keyPrefix() default "rate_limit:";
    /**
     * 限流时间,单位秒
     */
    int time() default 60;

    /**
     * 限流次数
     */
    int count() default 100;

    /**
     * 类型：api、method，默认为api
     */
    String limitType() default "api";

}
