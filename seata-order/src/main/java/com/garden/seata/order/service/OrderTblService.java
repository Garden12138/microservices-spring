package com.garden.seata.order.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.garden.seata.order.entity.OrderTblEntity;

/**
 * 
 *
 * @author Garden
 * @email 
 * @date 2023-06-20 14:18:29
 */
public interface OrderTblService extends IService<OrderTblEntity> {

    void create(String userId, String commodityCode, Integer count);

}

