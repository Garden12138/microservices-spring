package com.garden.consumer.controller;

import com.garden.consumer.feign.ProviderFeign;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Created by Garden on 7/29/21 5:38 PM
 */
@RestController
@RefreshScope
public class ConsumerController {

    private static Logger logger = LoggerFactory.getLogger(ConsumerController.class);

    @Autowired
    private ProviderFeign providerFeign;

    @Value("${useLocalCache:false}")
    private boolean useLocalCache;

    @GetMapping("/hi")
    public String hi() {
        logger.info("invoke consumer hi");
        logger.error("mock invoke consumer error");
        return providerFeign.hi("consumer");
    }

    @GetMapping("/config/dev/useLocalCache")
    public boolean get() {
        return useLocalCache;
    }

}
