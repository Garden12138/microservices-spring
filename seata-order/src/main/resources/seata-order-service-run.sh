#!/bin/bash
docker stop seata-order-service
docker rm seata-order-service
docker rmi garden12138/seata-order-service:v2.0.0
docker build -t garden12138/seata-order-service:v2.0.0 -f seata-order-dockerfile .
docker run --name seata-order-service -d -p 8763:8763 -v /data/logs/microservices-seata-order:/data/logs garden12138/seata-order-service:v2.0.0