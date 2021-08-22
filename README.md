# microservices-spring

#### 项目介绍
* 微服务-Spring体系

#### 模块介绍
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
