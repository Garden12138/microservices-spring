#!/bin/bash
docker stop seata-account-service
docker rm seata-account-service
docker rmi garden12138/seata-account-service:v2.0.0
docker build -t garden12138/seata-account-service:v2.0.0 -f seata-account-dockerfile .
docker run --name seata-account-service -d -p 8763:8763 -v /data/logs/microservices-seata-account:/data/logs garden12138/seata-account-service:v2.0.0