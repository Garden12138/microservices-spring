package com.garden.seata.order.monitor;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.DistributionSummary;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

/**
 * 普罗米修斯监控管理类
 *
 * @author Garden
 * @date: 2023/10/9 16:24
 */
@Component
public class PrometheusCusMonitor {

    /**
     * 下单失败次数
     */
    private Counter orderErrorCount;

    /**
     * 下单总数
     */
    private Counter orderCount;

    /**
     * 下单累计金额
     */
    private DistributionSummary orderAmountSum;


    private final MeterRegistry registry;

    @Autowired
    public PrometheusCusMonitor(MeterRegistry registry) {
        this.registry = registry;
    }

    @PostConstruct
    private void init() {
        orderErrorCount = registry.counter("order_error_count", "status", "error");
        orderCount = registry.counter("order_count", "order", "order_tpl");
        orderAmountSum = registry.summary("order_amount_sum", "order", "order_tpl");
    }

    public Counter getOrderErrorCount() {
        return orderErrorCount;
    }

    public Counter getOrderCount() {
        return orderCount;
    }

    public DistributionSummary getOrderAmountSum() {
        return orderAmountSum;
    }

}
