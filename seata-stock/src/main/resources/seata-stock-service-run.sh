#!/bin/bash
docker stop seata-stock-service
docker rm seata-stock-service
docker rmi garden12138/seata-stock-service:v1.0.0
docker build -t garden12138/seata-stock-service:v1.0.0 -f seata-stock-dockerfile .
docker run --name seata-stock-service -d -p 8763:8763 -v /data/logs/microservices-seata-stock:/data/logs garden12138/seata-stock-service:v1.0.0