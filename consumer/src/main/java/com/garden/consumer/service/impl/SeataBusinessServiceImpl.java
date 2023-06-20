package com.garden.consumer.service.impl;


import com.garden.consumer.feign.OrderTblFeign;
import com.garden.consumer.feign.StockTblFeign;
import com.garden.consumer.service.SeataBusinessService;
import io.seata.spring.annotation.GlobalTransactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("seataBusinessService")
public class SeataBusinessServiceImpl  implements SeataBusinessService {

    @Autowired
    private StockTblFeign stockTblFeign;

    @Autowired
    private OrderTblFeign orderTblFeign;

    @GlobalTransactional
    public void purchase(String userId, String commodityCode, int orderCount) {
        // 先减库存后创建订单
        stockTblFeign.deduct(commodityCode, orderCount);
        orderTblFeign.create(userId, commodityCode, orderCount);
    }
}
