#!/bin/bash
docker stop provider-service
docker rm provider-service
docker rmi garden12138/provider-service:v1.0.0
docker build -t garden12138/provider-service:v1.0.0 -f provider-dockerfile .
docker run --name provider-service -d -p 8762:8762 -v /data/logs/microservices-provider:/data/logs garden12138/provider-service:v1.0.0