package com.garden.seata.order.service.impl;

import com.garden.seata.order.entity.OrderTblEntity;
import com.garden.seata.order.mapper.OrderTblMapper;
import com.garden.seata.order.service.OrderTblService;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;


@Service("orderTblService")
public class OrderTblServiceImpl extends ServiceImpl<OrderTblMapper, OrderTblEntity> implements OrderTblService {

}
