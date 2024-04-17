package com.garden.consumer.service;

import java.time.LocalDate;
import java.util.Map;

/**
 * @author Garden
 * @date: 2024/4/17 10:31
 */
public interface UserSignService {

    boolean doSign(int uid, LocalDate date);

    boolean checkSign(int uid, LocalDate date);

    long getSignCount(int uid, LocalDate date);

    LocalDate getFirstSignDate(int uid, LocalDate date);

    long getContinuousSignCount(int uid, LocalDate date);

    Map<String, Boolean> getSignInfo(int uid, LocalDate date);

}
