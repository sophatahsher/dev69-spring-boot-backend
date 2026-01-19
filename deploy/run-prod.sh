#!/bin/bash

APP_NAME="dev69"

echo "Starting PRODUCTION environment..."

export SPRING_PROFILES_ACTIVE=prod
export DB_URL=jdbc:postgresql://prod-db:5432/devdb
export DB_USER=prod_user
export DB_PASS=VERY_STRONG_PASSWORD
export APP_JWT_SECRET=THIS_IS_A_SECURE_PROD_SECRET_64_CHARS_LONG

# java -Xms512m -Xmx1024m -jar app.jar

PID=$(pgrep -f "$APP_NAME")

if [ -n "$PID" ]; then
  echo "Stopping existing app (PID=$PID)"
  kill "$PID"
  sleep 5
fi

echo "Starting PRODUCTION environment..."
java -jar app.jar