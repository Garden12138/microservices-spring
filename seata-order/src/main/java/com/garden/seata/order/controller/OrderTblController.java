package com.garden.seata.order.controller;


import com.garden.seata.order.service.OrderTblService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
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

}
