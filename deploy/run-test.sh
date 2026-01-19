#!/bin/bash

echo "Starting QA environment..."

export SPRING_PROFILES_ACTIVE=test
export DB_URL=jdbc:postgresql://qa-db:5432/devdb
export DB_USER=dev69
export DB_PASS=dev69
export APP_JWT_SECRET=THIS_IS_A_SECURE_QA_SECRET_32_CHARS_LONG

java -jar target/dev69-0.0.1-SNAPSHOT.jar
