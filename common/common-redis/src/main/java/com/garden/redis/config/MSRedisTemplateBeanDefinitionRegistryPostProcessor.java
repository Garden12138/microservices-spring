package com.garden.redis.config;

import com.garden.redis.properties.GardenRedisMasterSlaveProperties;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.pool2.impl.GenericObjectPoolConfig;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.BeanDefinitionRegistryPostProcessor;
import org.springframework.beans.factory.support.GenericBeanDefinition;
import org.springframework.boot.context.properties.bind.BindResult;
import org.springframework.boot.context.properties.bind.Binder;
import org.springframework.context.EnvironmentAware;
import org.springframework.core.env.Environment;
import org.springframework.data.redis.connection.RedisPassword;
import org.springframework.data.redis.connection.RedisStandaloneConfiguration;
import org.springframework.data.redis.connection.lettuce.LettuceClientConfiguration;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.connection.lettuce.LettucePoolingClientConfiguration;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.List;

/**
 * @author Garden
 * @date: 2024/3/19 10:36
 */
@Slf4j
@Component
public class MSRedisTemplateBeanDefinitionRegistryPostProcessor implements BeanDefinitionRegistryPostProcessor, EnvironmentAware {

    private GardenRedisMasterSlaveProperties gardenRedisMasterSlaveProperties;

    @Override
    public void postProcessBeanDefinitionRegistry(BeanDefinitionRegistry beanDefinitionRegistry) throws BeansException {
        List<GardenRedisMasterSlaveProperties.GardenRedisMasterSlaveNode> nodes = gardenRedisMasterSlaveProperties.getNodes();
        for (GardenRedisMasterSlaveProperties.GardenRedisMasterSlaveNode node : nodes) {
            GenericBeanDefinition beandefinition = new GenericBeanDefinition();
            beandefinition.setBeanClass(gardenRedisMasterSlaveProperties.getBeanClass());
            GenericObjectPoolConfig poolConfig = localPoolConfig(node.getLettucePoolMaxActive(), node.getLettucePoolMaxIdle(), node.getLettucePoolMaxWait(), node.getLettucePoolMinIdle());
            RedisStandaloneConfiguration redisConfig = localRedisConfig(node.getHost(), node.getPort(), node.getPassword(), node.getDatabase());
            LettuceConnectionFactory connectionFactory = localLettuceConnectionFactory(redisConfig, poolConfig);
            beandefinition.getPropertyValues().add("connectionFactory", connectionFactory);
            beandefinition.getPropertyValues().add("keySerializer", keySerializer());
            beandefinition.getPropertyValues().add("hashKeySerializer", keySerializer());
            beandefinition.getPropertyValues().add("valueSerializer", valueSerializer());
            beandefinition.getPropertyValues().add("hashValueSerializer", valueSerializer());
            beanDefinitionRegistry.registerBeanDefinition(node.getName(), beandefinition);
            log.info("bean : {} registry success", node.getName());
        }
    }

    @Override
    public void postProcessBeanFactory(ConfigurableListableBeanFactory configurableListableBeanFactory) throws BeansException {

    }

    @Override
    public void setEnvironment(Environment environment) {
        BindResult<GardenRedisMasterSlaveProperties> bindResult = Binder.get(environment).bind("garden.redis.master-slave", GardenRedisMasterSlaveProperties.class);
        gardenRedisMasterSlaveProperties = bindResult.get();
    }

    public GardenRedisMasterSlaveProperties getGardenRedisMasterSlaveProperties() {
        return this.gardenRedisMasterSlaveProperties;
    }

    /**
     * 连接池属性
     *
     * @param maxActive
     * @param maxIdle
     * @param maxWait
     * @param minIdle
     * @return
     */
    private GenericObjectPoolConfig localPoolConfig(Integer maxActive, Integer maxIdle, Long maxWait, Integer minIdle) {
        GenericObjectPoolConfig config = new GenericObjectPoolConfig();
        config.setMaxTotal(maxActive);
        config.setMaxIdle(maxIdle);
        config.setMinIdle(minIdle);
        config.setMaxWaitMillis(maxWait);
        return config;
    }

    /**
     * Redis单例配置
     *
     * @param host
     * @param port
     * @param password
     * @param database
     * @return
     */
    private RedisStandaloneConfiguration localRedisConfig(String host, Integer port, String password, Integer database) {
        RedisStandaloneConfiguration config = new RedisStandaloneConfiguration();
        config.setHostName(host);
        config.setPassword(RedisPassword.of(password));
        config.setPort(port);
        config.setDatabase(database);
        return config;
    }

    /**
     * 根据连接池配置、Redis单例配置创建连接工厂
     *
     * @param localRedisConfig
     * @param localPoolConfig
     * @return
     */
    private LettuceConnectionFactory localLettuceConnectionFactory(RedisStandaloneConfiguration localRedisConfig,
                                                                         GenericObjectPoolConfig localPoolConfig) {
        LettuceClientConfiguration clientConfig =
                LettucePoolingClientConfiguration.builder().commandTimeout(Duration.ofMillis(100))
                        .poolConfig(localPoolConfig).build();
        LettuceConnectionFactory factory = new LettuceConnectionFactory(localRedisConfig, clientConfig);
        factory.afterPropertiesSet();
        return factory;
    }

    /**
     * key 序列化方式
     */
    private RedisSerializer<String> keySerializer() {
        return new StringRedisSerializer();
    }

    /**
     * value 序列化方式
     */
    private RedisSerializer<Object> valueSerializer() {
        return new GenericJackson2JsonRedisSerializer();
    }


}
