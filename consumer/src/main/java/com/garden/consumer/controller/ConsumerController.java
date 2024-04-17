package com.garden.consumer.controller;

import com.garden.consumer.entity.SpringCacheDemo;
import com.garden.consumer.feign.ProviderFeign;
import com.garden.consumer.service.*;
import com.garden.consumer.service.impl.RedisMessageQueueProducer;
import com.garden.redis.annotation.RedisLock;
import com.garden.redis.annotation.RedisRateLimiter;
import com.garden.redis.utils.*;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RBucket;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpSession;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Created by Garden on 7/29/21 5:38 PM
 */
@Slf4j
@RestController
@RefreshScope
public class ConsumerController {

    @Autowired
    private ProviderFeign providerFeign;

    @Value("${useLocalCache:false}")
    private boolean useLocalCache;

    @Autowired
    private RedisUtil redisUtil;

    @Autowired
    private RedisBloomFilterHelper redisBloomFilterHelper;

    @Autowired
    private RedisBloomFilterUtil redisBloomFilterUtil;

    @Autowired
    private SpringCacheDemoService springCacheDemoService;

    @Autowired
    private RedisMasterSlaveUtil redisMasterSlaveUtil;

    @Autowired
    private RedissonClient redissonClient;

    @Autowired
    private CounterService counterService;

    @Autowired
    private LookupTableService lookupTableService;

    @Autowired
    private SetOpsService setOpsService;

    @Autowired
    private RedisRateLimiterService redisRateLimiterService;

    @Autowired
    private RedisMessageQueueProducer redisMessageQueueProducer;

    @Autowired
    private UserSignService userSignService;

    @GetMapping("/hi")
    public String hi() {
        return providerFeign.hi("consumer");
    }

    @GetMapping("/config/dev/useLocalCache")
    public boolean get() {
        return useLocalCache;
    }

    @GetMapping("/redisStringAdd")
    public boolean redisStringAdd(@RequestParam String key, @RequestParam String value) {
        return redisUtil.set(key, value);
    }

    @GetMapping("/redisStringGet")
    public String redisStringGet(@RequestParam String key) {
        return String.valueOf(redisUtil.get(key));
    }

    @GetMapping("/addRedisBloomFilter")
    public boolean addRedisBloomFilter(@RequestParam String filterName, @RequestParam String value) {
        try {
            redisBloomFilterUtil.addByBloomFilter(redisBloomFilterHelper, filterName, value);
        } catch (Exception e) {
            return false;
        }
        return true;
    }

    @GetMapping("/checkRedisBloomFilter")
    public boolean checkRedisBloomFilter(@RequestParam String filterName, @RequestParam String value) {
        return redisBloomFilterUtil.includeByBloomFilter(redisBloomFilterHelper, filterName, value);
    }

    /**
     * ab -n 10 -c 10 http://localhost:8763/redisSingleLock?key=user:garden
     *
     * @param key
     * @return
     */
    @GetMapping("/redisSingleLock")
    @RedisLock(retryTimes = 3)
    public Boolean redisSingleLock(@RequestParam String key) {
        log.info("redisSingleLock method doing...");
        try {
            log.info("thread {} is sleeping,", Thread.currentThread().getName());
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return true;
    }

    /**
     * ab -n 20 -c 10 http://localhost:8763/redisDistributedLock?key=user:garden
     *
     * @param key
     * @return
     */
    @GetMapping("/redisDistributedLock")
    @RedisLock(retryTimes = 3, model = "distributed")
    public Boolean redisDistributedLock(@RequestParam String key) {
        log.info("redisDistributedLock method doing...");
        try {
            log.info("thread {} is sleeping,", Thread.currentThread().getName());
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return true;
    }

    @GetMapping("/springcacheredis")
    public Object springCacheRedis(@RequestParam String method, @RequestParam Long id, @RequestParam String name) {
        log.info("springCacheRedis method doing...");
        try {
            if ("save".equals(method)) {
                SpringCacheDemo springCacheDemo = new SpringCacheDemo();
                springCacheDemo.setId(id);
                springCacheDemo.setName(name);
                return springCacheDemoService.save(springCacheDemo);
            } else if ("get".equals(method)) {
                return springCacheDemoService.getById(id);
            } else if ("delete".equals(method)) {
                return springCacheDemoService.deleteById(id);
            } else {
                throw new RuntimeException("springCacheRedis occur exception：invalid method");
            }
        } catch (Exception e) {
            log.error("springCacheRedis occur exception：{}", e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @GetMapping("/redisMasterSlaveStringAdd")
    public boolean redisMasterSlaveStringAdd(@RequestParam String key, @RequestParam String value) {
        return redisMasterSlaveUtil.set(key, value);
    }

    @GetMapping("/redisMasterSlaveStringGet")
    public String redisMasterSlaveStringGet(@RequestParam String key) {
        return String.valueOf(redisMasterSlaveUtil.get(key));
    }

    @GetMapping("/redissonStringAdd")
    public boolean redissonStringAdd(@RequestParam String key, @RequestParam String value) {
        RBucket<String> rBucket = redissonClient.getBucket(key);
        rBucket.set(value);
        return true;
    }

    @GetMapping("/redissonStringGet")
    public String redissonStringGet(@RequestParam String key) {
        RBucket<String> rBucket = redissonClient.getBucket(key);
        return rBucket.get();
    }

    @GetMapping("/redisSessionSet")
    public String redisSessionSet(@RequestParam(name = "value") String value, HttpSession session) {
        session.setAttribute("value", value);
        return session.getId();
    }

    @GetMapping("/redisSessionGet")
    public Map<String, Object> redisSessionGet(HttpSession session) {
        Object value = session.getAttribute("value");
        Map<String, Object> r = new HashMap<>();
        r.put("sessionId", session.getId());
        r.put("value", value);
        return r;
    }

    @GetMapping("/counter")
    public long counter(@RequestParam String method, @RequestParam String key) {
        if ("increment".equals(method)) {
            return counterService.increment(key);
        } else if ("getCount".equals(method)) {
            return counterService.getCount(key);
        } else if ("reset".equals(method)) {
            counterService.reset(key);
            return 0L;
        } else {
            throw new RuntimeException("counter occur exception：invalid method");
        }
    }

    @GetMapping("/lookupTableSet")
    public boolean lookupTableSet(@RequestParam String key, @RequestParam String field, @RequestParam Object value) {
        return lookupTableService.hset(key, field, value);
    }

    @GetMapping("/setOpsAdd")
    public long setOpsAdd(@RequestParam String key, @RequestParam Object value) {
        return setOpsService.addToSet(key, value);
    }

    @GetMapping("/setOps")
    public Set<Object> setOps(@RequestParam String method, @RequestParam String key1, @RequestParam String key2) {
        if ("union".equals(method)) {
            return setOpsService.union(key1, key2);
        } else if ("intersect".equals(method)) {
            return setOpsService.intersect(key1, key2);
        } else if ("difference".equals(method)) {
            ;
            return setOpsService.difference(key1, key2);
        } else {
            throw new RuntimeException("setOps occur exception：invalid method");
        }
    }

    /**
     * ab -n 50 -c 10 http://localhost:8763/redisApiRateLimiter
     * ab -n 1 -c 1 http://localhost:8763/redisApiRateLimiter
     *
     * @return
     */
    @RedisRateLimiter(time = 120, count = 50)
    @GetMapping("/redisApiRateLimiter")
    public String redisApiRateLimiter() {
        return "success";
    }

    /**
     * ab -n 50 -c 10 http://localhost:8763/redisMethodRateLimiter
     * ab -n 1 -c 1 http://localhost:8763/redisMethodRateLimiter
     *
     * @return
     */
    @GetMapping("/redisMethodRateLimiter")
    public String redisMethodRateLimiter() {
        redisRateLimiterService.doMethod();
        return "success";
    }

    @GetMapping("/redisMessageQueueProducer")
    public String redisMessageQueueProducer(@RequestParam String method, @RequestParam String topic, @RequestParam String message) {
        if ("pub".equals(method)) {
            redisMessageQueueProducer.sendMessageByPub(topic, message);
        } else if ("list".equals(method)) {
            redisMessageQueueProducer.sendMessageByList(topic, message);
        } else if ("stream".equals(method)) {
            redisMessageQueueProducer.sendMessageByStream(topic, message);
        } else {
            throw new RuntimeException("redisMessageQueueProducer occur exception：invalid method");
        }
        return "success";
    }

    @GetMapping("/redisBitmapSign")
    public String redisBitmapSign(@RequestParam Integer uid, @RequestParam String d) {
        LocalDate today = LocalDate.parse(d, DateTimeFormatter.ofPattern("yyyy-MM-dd"));

        {   // doSign
            boolean signed = userSignService.doSign(uid, today);
            if (signed) {
                log.info("您已签到：" + today.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
            } else {
                log.info("签到完成：" + today.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
            }
        }

        {   // checkSign
            boolean signed = userSignService.checkSign(uid, today);
            if (signed) {
                log.info("您已签到：" + today.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
            } else {
                log.info("尚未签到：" + today.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
            }
        }

        {   // getSignCount
            long count = userSignService.getSignCount(uid, today);
            log.info("本月签到次数：" + count);
        }

        {   // getContinuousSignCount
            long count = userSignService.getContinuousSignCount(uid, today);
            log.info("连续签到次数：" + count);
        }

        {   // getFirstSignDate
            LocalDate date = userSignService.getFirstSignDate(uid, today);
            log.info("本月首次签到：" + date.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        }

        {   // getSignInfo
            log.info("当月签到情况：");
            Map<String, Boolean> signInfo = new TreeMap<>(userSignService.getSignInfo(uid, today));
            for (Map.Entry<String, Boolean> entry : signInfo.entrySet()) {
                log.info(entry.getKey() + ": " + (entry.getValue() ? "√" : "-"));
            }
        }
        return "success";
    }

}
