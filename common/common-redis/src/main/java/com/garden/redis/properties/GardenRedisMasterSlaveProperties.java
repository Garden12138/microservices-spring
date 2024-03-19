package com.garden.redis.properties;

import lombok.Data;

import java.util.List;

/**
 * @author Garden
 * @date: 2024/3/19 10:32
 */
@Data
public class GardenRedisMasterSlaveProperties {

    private Class<?> beanClass;

    private List<GardenRedisMasterSlaveNode> nodes;

    @Data
    public static class GardenRedisMasterSlaveNode {

        private String name;
        private String host;
        private Integer port;
        private String password;
        private Integer database;
        private Integer lettucePoolMaxActive;
        private Long lettucePoolMaxWait;
        private Integer lettucePoolMaxIdle;
        private Integer lettucePoolMinIdle;

    }

}
