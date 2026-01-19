#!/bin/bash

echo "Starting DEV environment..."

mvn spring-boot:run \
  -Dspring-boot.run.arguments=--spring.profiles.active=dev
