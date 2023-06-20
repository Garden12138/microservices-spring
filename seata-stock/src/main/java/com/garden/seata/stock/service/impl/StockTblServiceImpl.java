package com.garden.seata.stock.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.garden.seata.stock.entity.StockTblEntity;
import com.garden.seata.stock.mapper.StockTblMapper;
import com.garden.seata.stock.service.StockTblService;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;


@Service("stockTblService")
public class StockTblServiceImpl extends ServiceImpl<StockTblMapper, StockTblEntity> implements StockTblService {

    @Transactional
    public void deduct(String commodityCode, int count) {
        StockTblEntity stock = this.getOne(new QueryWrapper<StockTblEntity>().eq("commodity_code", commodityCode));
        if (null == stock) {
            throw new RuntimeException("stock branch exception: stock is null");
        }
        stock.setCount(stock.getCount() - count);
        this.updateById(stock);
    }

}
