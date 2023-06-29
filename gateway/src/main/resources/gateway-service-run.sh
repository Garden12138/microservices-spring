#!/bin/bash
docker stop gateway-service
docker rm gateway-service
docker rmi garden12138/gateway-service:v1.0.0
docker build -t garden12138/gateway-service:v1.0.0 -f gateway-dockerfile .
docker run --name gateway-service -d -p 8763:8763 -v /data/logs/microservices-gateway:/data/logs garden12138/gateway-service:v1.0.0