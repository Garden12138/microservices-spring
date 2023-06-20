package com.garden.seata.stock.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * @author Garden
 * @version 1.0
 * @date 2023-06-20 14:55:44
 */

@Data
@TableName("stock_tbl")
public class StockTblEntity {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    private String commodityCode;
    private Integer count;

}
