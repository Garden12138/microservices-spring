package com.garden.seata.order.controller;


import com.garden.seata.order.service.OrderTblService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import lombok.extern.slf4j.Slf4j;


/**
 * 
 *
 * @author Garden
 * @version 1.0
 * @date 2023-06-20 14:18:29
 */
@Slf4j
@RestController
@RequestMapping("/api/ordertbl")
public class OrderTblController {

    @Autowired
    private OrderTblService orderTblService;

    @GetMapping("/create")
    public Boolean create(@RequestParam(name = "userId") String userId, @RequestParam(name = "commodityCode") String commodityCode, @RequestParam(name = "count") Integer count) {
        orderTblService.create(userId, commodityCode, count);
        return true;
    }

}
