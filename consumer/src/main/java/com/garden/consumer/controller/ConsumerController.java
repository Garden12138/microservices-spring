package com.garden.consumer.controller;

import com.garden.consumer.feign.ProviderFeign;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Created by Garden on 7/29/21 5:38 PM
 */
@RestController
public class ConsumerController {

    @Autowired
    private ProviderFeign providerFeign;

    @GetMapping("/hi")
    public String hi() {
        return providerFeign.hi("consumer");
    }

}
