# microservices-spring

#### 项目介绍
* 微服务-Spring体系V1
* 框架版本
  * spring-boot：2.4.2
  * spring-cloud：2020.0.1
  * spring-cloud-alibaba：2021.1
* 集成生态
  * Nacos + SpringCloud Gateway + SprngCloud Sleuth + Zipkin + Sentinel + Seata + Logback

#### 模块介绍
* gateway：业务网关-8764
* consumer：服务消费者-8763
* provider：服务提供者-8762
* seata-account：Seata账户服务-8765
* seata-order：Seata订单服务-8766
* seata-stock：Seata仓储服务-8767

#### 本地启动基础服务
* nacos
  ```
  cd /Users/cengjiada/Documents/study/gitee/nacos/distribution/target/nacos-server-2.0.3-SNAPSHOT/nacos/bin
  bash startup.sh -m standalone
  ```
  
* zipkin
  ```
  cd /Users/cengjiada/Documents/study/bash/zipkin
  java -jar zipkin.jar
  ```
  
* sentinel-dashboard
  ```
  cd /Users/cengjiada/Downloads
  java -Dserver.port=8748 -Dcsp.sentinel.dashboard.server=localhost:8748 -Dproject.name=sentinel-dashboard -jar sentinel-dashboard-1.8.2.jar
  ```
  
#### docker启动基础服务
* nacos
  ```
  docker pull nacos/nacos-server:1.4.1
  docker run --name nacos --restart=always -d -p 8848:8848 -e MODE=standalone nacos/nacos-server:1.4.1
  ```
  
* zipkin
  ```
  docker pull openzipkin/zipkin:latest
  docker run --name zipkin --restart=always -d -p 9411:9411 openzipkin/zipkin:latest
  ```
  
* sentinel-dashboard
  ```
  docker pull garden12138/sentinel-dashboard:1.8.0
  docker run --name sentinel-dashboard --restart=always -d -p 8748:8080 -e sentinel.dashboard.auth.username=sentinel -e sentinel.dashboard.auth.password=garden520 garden12138/sentinel-dashboard:1.8.0
  ```

* [elk stack](https://gitee.com/FSDGarden/learn-note/blob/master/elk/Use%20docker%20deploy%20elk%20stack.md)

#### 基础服务远程访问方式
* nacos
  ```
  http://159.75.138.212:8848/nacos
  nacos/garden520
  ```

* zipkin
  ```
  http://159.75.138.212:9411/zipkin/
  ```

* sentinel-dashboard
  ```
  http://159.75.138.212:8748/#/login
  sentinel/garden520
  ```

* kibana
  ```
  http://114.132.78.39:5601/
  elastic/garden520
  ```
  
#### 参考文献

* [Spring Cloud](https://spring.io/projects/spring-cloud)
* [版本说明](https://github.com/alibaba/spring-cloud-alibaba/wiki/%E7%89%88%E6%9C%AC%E8%AF%B4%E6%98%8E)
* [Dockerhub nacos-server](https://hub.docker.com/r/nacos/nacos-server)
* [Dockerhub zipkin](https://hub.docker.com/r/openzipkin/zipkin)
* [zipkin 常规 logback 日志 在 logstash 的管道配置](https://gitee.com/FSDGarden/learn-note/blob/master/elk/log2logstashPipelineConfig/zipkin-general-logback's%20log%20in%20logstash%20pipeline%20config.md)
* [zipkin 自定义 logback 日志 在 logstash 的管道配置](https://gitee.com/FSDGarden/learn-note/blob/master/elk/log2logstashPipelineConfig/zipkin-customize-logback's%20log%20in%20logstash%20pipeline%20config.md)
