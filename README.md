# microservices-spring

#### 项目介绍
* 微服务-Spring体系
* 框架版本
  * spring-boot：2.4.2
  * spring-cloud：2020.0.1
  * spring-cloud-alibaba：2021.1

#### 模块介绍
* gateway：业务网关
* consumer：服务消费者
* provider：服务提供者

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
* sentinel
  ```
  cd /Users/cengjiada/Downloads
  java -Dserver.port=8748 -Dcsp.sentinel.dashboard.server=localhost:8748 -Dproject.name=sentinel-dashboard -jar sentinel-dashboard-1.8.2.jar
  ```
  
#### 参考文献

* [Spring Cloud](https://spring.io/projects/spring-cloud)
* [版本说明](https://github.com/alibaba/spring-cloud-alibaba/wiki/%E7%89%88%E6%9C%AC%E8%AF%B4%E6%98%8E)
