# dev69-spring-boot-backend
Welcome to my Java **Spring Boot 4.0.1 - Features Integration**

## Re-install && Refresh Packages
```bash
mvn -DskipTests clean package
```
OR
```bash
rm -rf target
mvn -U -DskipTests clean spring-boot:run
```

### Prometheus Integration
1) Add Prometheus dependency (pom.xml)

```bash
<dependency>
  <groupId>io.micrometer</groupId>
  <artifactId>micrometer-registry-prometheus</artifactId>
</dependency>
```
**Rebuild**
```bash
rm -rf target
mvn -U -DskipTests clean spring-boot:run
```

2) Expose prometheus actuator endpoint
```bash
management.endpoints.web.exposure.include=health,info,metrics,prometheus
```
**Restart App**

3) Confirm it’s registered

First check actuator index:
```bash
curl http://localhost:8080/actuator
```
You should see "prometheus" in _links.
Then
```bash
curl http://localhost:8080/actuator/prometheus
```

**Rebuild**
```bash
docker compose -f monitoring-compose.yml down
docker compose -f monitoring-compose.yml up -d
```
**Prometheus Login Test**
```bash
http://localhost:9090
```

**Grafana Login Test**
```bash
http://localhost:3033
```

