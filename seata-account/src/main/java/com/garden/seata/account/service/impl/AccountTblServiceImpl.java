package com.garden.seata.account.service.impl;

import com.garden.seata.account.entity.AccountTblEntity;
import com.garden.seata.account.mapper.AccountTblMapper;
import com.garden.seata.account.service.AccountTblService;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;



@Service("accountTblService")
public class AccountTblServiceImpl extends ServiceImpl<AccountTblMapper, AccountTblEntity> implements AccountTblService {

}
