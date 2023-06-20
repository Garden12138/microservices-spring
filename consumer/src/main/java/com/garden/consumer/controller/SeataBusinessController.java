package com.garden.consumer.controller;

import com.garden.consumer.feign.ProviderFeign;
import com.garden.consumer.service.SeataBusinessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Created by Garden on 7/29/21 5:38 PM
 */
@RestController
@RequestMapping("/api/seata")
public class SeataBusinessController {

    @Autowired
    private SeataBusinessService seataBusinessService;

    /**
     * 购买下单，模拟全局事务提交
     *
     * @return
     */
    @GetMapping("/purchase/commit")
    public Boolean purchaseCommit() {
        seataBusinessService.purchase("1001", "2001", 1);
        return true;
    }

    /**
     * 购买下单，模拟全局事务回滚
     *
     * @return
     */
    @GetMapping("/purchase/rollback")
    public Boolean purchaseRollback() {
        try {
            seataBusinessService.purchase("1002", "2001", 1);
        } catch (Exception e) {
            return false;
        }
        return true;
    }

}
