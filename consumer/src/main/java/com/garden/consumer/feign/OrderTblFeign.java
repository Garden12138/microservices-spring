package com.garden.consumer.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;

/**
 * Created by Garden on 7/29/21 5:34 PM
 */
@FeignClient(value = "seata-order", path = "/api/ordertbl")
public interface OrderTblFeign {

    @GetMapping("/create")
    Boolean create(@RequestParam(name = "userId") String userId, @RequestParam(name = "commodityCode") String commodityCode, @RequestParam(name = "count") Integer count);

}
