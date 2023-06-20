package com.garden.seata.account.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Garden
 * @version 1.0
 * @date 2023-06-19 16:00:57
 */

@Data
@TableName("account_tbl")
public class AccountTblEntity {

    @TableId(value = "id",type = IdType.AUTO)
    private Long id;
    private String userId;
    private BigDecimal money;

}
