package com.garden.seata.stock.controller;


import com.garden.seata.stock.service.StockTblService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import lombok.extern.slf4j.Slf4j;


/**
 * 
 *
 * @author Garden
 * @version 1.0
 * @date 2023-06-20 14:55:44
 */
@Slf4j
@RestController
@RequestMapping("/api/stocktbl")
public class StockTblController {

    @Autowired
    private StockTblService stockTblService;

    @GetMapping(path = "/deduct")
    public Boolean deduct(@RequestParam(name = "commodityCode") String commodityCode, @RequestParam(name = "count") Integer count) {
        stockTblService.deduct(commodityCode, count);
        return true;
    }

}
