package com.garden.consumer.service;

import java.math.BigDecimal;


/**
 * @author Garden
 * @email
 * @date 2023-06-19 16:00:57
 */
public interface SeataBusinessService {

    void purchase(String userId, String commodityCode, int orderCount);

}

