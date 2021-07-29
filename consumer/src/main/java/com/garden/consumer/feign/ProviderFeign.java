package com.garden.consumer.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Created by Garden on 7/29/21 5:34 PM
 */
@FeignClient(value = "provider")
public interface ProviderFeign {

    @GetMapping("/hi")
    String hi(@RequestParam(value = "name", defaultValue = "consumer",required = false) String name);

}
