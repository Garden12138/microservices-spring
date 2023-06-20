package com.garden.seata.account.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.garden.seata.account.entity.AccountTblEntity;

import java.math.BigDecimal;


/**
 * 
 *
 * @author Garden
 * @email 
 * @date 2023-06-19 16:00:57
 */
public interface AccountTblService extends IService<AccountTblEntity> {

    void debit(String userId, BigDecimal num);

}

