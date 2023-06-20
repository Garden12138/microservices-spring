package com.garden.seata.order.fegin;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;

/**
 * Created by Garden on 7/29/21 5:34 PM
 */
@FeignClient(value = "seata-account", path = "/api/accounttbl")
public interface AccountTblFeign {

    @GetMapping("/debit")
    Boolean debit(@RequestParam(name = "userId") String userId, @RequestParam(name = "money") BigDecimal money);

}
