package com.garden.oauth2server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author Garden
 * @date: 2025/2/8 14:21
 * http://localhost:9401/oauth/authorize?response_type=code&client_id=Is3Sm7qA&redirect_uri=http://www.baidu.com&scope=all&state=normal
 */
@SpringBootApplication
public class Oauth2ServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(Oauth2ServerApplication.class, args);
    }

}
