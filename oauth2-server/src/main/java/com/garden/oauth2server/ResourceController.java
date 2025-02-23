package com.garden.oauth2server;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Garden
 * @date: 2025/2/22 15:49
 */
@RestController
@RequestMapping("/resource")
public class ResourceController {

    @RequestMapping("/hi")
    public String hi() {
        return "hello, i'm resource server";
    }

}
