package com.garden.seata.order.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;


/**
 * @author Garden
 * @version 1.0
 * @date 2023-06-20 14:18:29
 */
@Data
@TableName("order_tbl")
public class OrderTblEntity {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    private String userId;
    private String commodityCode;
    private Integer count;
    private BigDecimal money;

}
