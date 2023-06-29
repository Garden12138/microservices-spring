#!/bin/bash
docker stop consumer-service
docker rm consumer-service
docker rmi garden12138/consumer-service:v1.0.0
docker build -t garden12138/consumer-service:v1.0.0 -f consumer-dockerfile .
docker run --name consumer-service -d -p 8763:8763 -v /data/logs/microservices-consumer:/data/logs garden12138/consumer-service:v1.0.0