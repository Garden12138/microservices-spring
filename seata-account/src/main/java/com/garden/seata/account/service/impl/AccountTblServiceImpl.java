package com.garden.seata.account.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.garden.seata.account.entity.AccountTblEntity;
import com.garden.seata.account.mapper.AccountTblMapper;
import com.garden.seata.account.service.AccountTblService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Objects;


@Slf4j
@Service("accountTblService")
public class AccountTblServiceImpl extends ServiceImpl<AccountTblMapper, AccountTblEntity> implements AccountTblService {

    private static final String ERROR_USER_ID = "1002";

    @Transactional(rollbackFor = Exception.class)
    public void debit(String userId, BigDecimal num) {
        log.info("扣减账户余额开始...");
        AccountTblEntity account = this.getOne(new QueryWrapper<AccountTblEntity>().eq("user_id", userId));
        if (null == account) {
            throw new RuntimeException("account branch exception: account is null");
        }
        account.setMoney(account.getMoney().subtract(num));
        this.updateById(account);
        log.info("扣减账户余额结束...");
        // 用于校验分支事务回滚
        if (ERROR_USER_ID.equals(userId)) {
            throw new RuntimeException("account branch exception: account is invalid");
        }
    }

}
