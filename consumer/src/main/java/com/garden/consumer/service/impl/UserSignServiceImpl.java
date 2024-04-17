package com.garden.consumer.service.impl;

import com.garden.consumer.service.UserSignService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.connection.BitFieldSubCommands;
import org.springframework.data.redis.core.RedisCallback;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author Garden
 * @date: 2024/4/17 10:33
 */
@Service
public class UserSignServiceImpl implements UserSignService {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    /**
     * 用户签到
     *
     * @param uid
     * @param date
     * @return
     */
    @Override
    public boolean doSign(int uid, LocalDate date) {
        int offset = date.getDayOfMonth() - 1;
        return Boolean.TRUE.equals(redisTemplate.opsForValue().setBit(buildSignKey(uid, date), offset, true));
    }

    /**
     * 检查用户是否签到
     *
     * @param uid
     * @param date
     * @return
     */
    @Override
    public boolean checkSign(int uid, LocalDate date) {
        int offset = date.getDayOfMonth() - 1;
        return Boolean.TRUE.equals(redisTemplate.opsForValue().getBit(buildSignKey(uid, date), offset));
    }

    /**
     * 获取用户签到次数
     *
     * @param uid
     * @param date
     * @return
     */
    @Override
    public long getSignCount(int uid, LocalDate date) {
        return redisTemplate.execute((RedisCallback<Long>) conn ->
                conn.bitCount(buildSignKey(uid, date).getBytes()));
    }

    /**
     * 获取当月首次签到日期
     *
     * @param uid
     * @param date
     * @return
     */
    @Override
    public LocalDate getFirstSignDate(int uid, LocalDate date) {
        long pos = redisTemplate.execute((RedisCallback<Long>) conn ->
                conn.bitPos(buildSignKey(uid, date).getBytes(), true));
        return pos < 0 ? null : date.withDayOfMonth((int) (pos + 1));
    }

    /**
     * 获取当月连续签到次数（中断一次则重新计算）
     *
     * @param uid
     * @param date
     * @return
     */
    @Override
    public long getContinuousSignCount(int uid, LocalDate date) {
        int signCount = 0;
        List<Long> list = redisTemplate.opsForValue().bitField(buildSignKey(uid, date),
                BitFieldSubCommands.create().get(BitFieldSubCommands.BitFieldType.unsigned(date.getDayOfMonth())).valueAt(0L));
        if (list != null && list.size() > 0) {
            // 取低位连续不为0的个数即为连续签到次数，当天尚未签到则忽略
            long v = list.get(0) == null ? 0 : list.get(0);
            for (int i = 0; i < date.getDayOfMonth(); i++) {
                if (v >> 1 << 1 == v) {
                    // 低位为0且非当天说明连续签到中断
                    if (i > 0) {
                        break;
                    }
                } else {
                    signCount += 1;
                }
                v >>= 1;
            }
        }
        return signCount;

    }

    /**
     * 获取当月签到情况
     *
     * @param uid
     * @param date
     * @return
     */
    @Override
    public Map<String, Boolean> getSignInfo(int uid, LocalDate date) {
        Map<String, Boolean> signMap = new HashMap<>();
        List<Long> list = redisTemplate.opsForValue().bitField(buildSignKey(uid, date),
                BitFieldSubCommands.create().get(BitFieldSubCommands.BitFieldType.unsigned(date.lengthOfMonth())).valueAt(0L));
        if (list != null && list.size() > 0) {
            // 由低位到高位，为0表示未签，为1表示已签
            long v = list.get(0) == null ? 0 : list.get(0);
            for (int i = date.lengthOfMonth(); i > 0; i--) {
                LocalDate d = date.withDayOfMonth(i);
                signMap.put(formatDate(d, "yyyy-MM-dd"), v >> 1 << 1 != v);
                v >>= 1;
            }
        }
        return signMap;
    }

    public static String formatDate(LocalDate date) {
        return formatDate(date, "yyyyMM");
    }

    public static String formatDate(LocalDate date, String pattern) {
        return date.format(DateTimeFormatter.ofPattern(pattern));
    }

    public static String buildSignKey(int uid, LocalDate date) {
        return String.format("u:sign:%d:%s", uid, formatDate(date));
    }



}
