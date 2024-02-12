package com.garden.redis.annotation;

import java.lang.annotation.*;

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Inherited
public @interface RedisLock {

    /**
     * redis key
     *
     * @return
     */
    String value() default "";

    /**
     * 过期时间
     *
     * @return mills
     */
    long expireMills() default 30000;

    /**
     * 重试次数
     *
     * @return retry times
     */
    int retryTimes() default 0;

    /**
     * 重试间隔
     *
     * @return mills
     */
    long retryDurationMills() default 200;

    /**
     * 模式：single为单机，distributed为集群
     *
     * @return
     */
    String model() default "single";

}
