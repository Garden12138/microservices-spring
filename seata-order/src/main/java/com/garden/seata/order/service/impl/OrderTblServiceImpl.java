package com.garden.seata.order.service.impl;

import com.garden.seata.order.entity.OrderTblEntity;
import com.garden.seata.order.fegin.AccountTblFeign;
import com.garden.seata.order.mapper.OrderTblMapper;
import com.garden.seata.order.service.OrderTblService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;


@Slf4j
@Service("orderTblService")
public class OrderTblServiceImpl extends ServiceImpl<OrderTblMapper, OrderTblEntity> implements OrderTblService {

    @Autowired
    private AccountTblFeign accountTblFeign;

    @Transactional
    public void create(String userId, String commodityCode, Integer count) {
        log.info("创建订单开始...");
        // 创建订单，默认单价为5
        BigDecimal orderMoney = new BigDecimal(count).multiply(new BigDecimal(5));
        OrderTblEntity order = new OrderTblEntity();
        order.setUserId(userId);
        order.setCommodityCode(commodityCode);
        order.setCount(count);
        order.setMoney(orderMoney);
        this.save(order);
        // 扣减账户余额
        accountTblFeign.debit(userId, orderMoney);
        log.info("创建订单结束...");
    }

}
