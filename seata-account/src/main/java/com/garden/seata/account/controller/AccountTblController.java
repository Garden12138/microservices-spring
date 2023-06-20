package com.garden.seata.account.controller;


import com.garden.seata.account.service.AccountTblService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;


/**
 * 
 *
 * @author Garden
 * @version 1.0
 * @date 2023-06-19 16:00:57
 */

@Slf4j
@RestController
@RequestMapping("/api/accounttbl")
public class AccountTblController {

    @Autowired
    private AccountTblService accountTblService;

    @GetMapping("/debit")
    public Boolean debit(@RequestParam(name = "userId") String userId, @RequestParam(name = "money")BigDecimal money) {
        accountTblService.debit(userId, money);
        return true;
    }

}
