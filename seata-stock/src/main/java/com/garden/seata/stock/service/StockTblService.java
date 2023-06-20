package com.garden.seata.stock.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.garden.seata.stock.entity.StockTblEntity;

/**
 * 
 *
 * @author Garden
 * @email 
 * @date 2023-06-20 14:55:44
 */
public interface StockTblService extends IService<StockTblEntity> {

    void deduct(String commodityCode, int count);

}

