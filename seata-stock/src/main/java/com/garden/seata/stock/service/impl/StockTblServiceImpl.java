package com.garden.seata.stock.service.impl;

import com.garden.seata.stock.entity.StockTblEntity;
import com.garden.seata.stock.mapper.StockTblMapper;
import com.garden.seata.stock.service.StockTblService;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;


@Service("stockTblService")
public class StockTblServiceImpl extends ServiceImpl<StockTblMapper, StockTblEntity> implements StockTblService {

}
