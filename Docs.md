### Spring Data JPA
*Spring Data JPA* is a framework that simplifies database interactions in Spring applications by providing a high-level abstraction over *JPA*, reducing boilerplate code and enabling easy implementation of CRUD operations.

### Build the JAR
```bash
mvn -DskipTests clean package
```
### Deploy
```bash
cd deploy
```
*Make scripts executable*
```
chmod +x run-dev.sh run-qa.sh run-prod.sh
```

### Check Application Health
```
GET http://localhost:8080/playground/check-health
```

###  Get List of Software Engineers
```
GET http://localhost:8080/api/v1/software-engineer
```

### Add new Software Engineer
```
POST http://localhost:8080/api/v1/software-engineer
Content-Type: application/json

{
    "name": "Sophat",
    "techStack": "Java, Spring Boot, NodeJs, PHP, Python"
}
```