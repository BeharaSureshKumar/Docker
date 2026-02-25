# Spring Boot Project - Complete Developer Guide

## 📋 Project Overview

This is a **Spring Boot 3.2.0** application with **Java 21**, featuring:
- ✅ Two REST API endpoints (live and dead)
- ✅ Spring Boot Actuator for health monitoring
- ✅ Docker and Docker Compose support
- ✅ Unit tests with JUnit 5
- ✅ Maven build configuration

**Location**: `D:\Projects\DokerExample`

---

## 🚀 Quick Start

### Prerequisites
```bash
java -version          # Requires Java 21
mvn -version          # Requires Maven 3.8.1+
docker -version       # Optional, for containerization
```

### 1. Build the Project
```bash
cd D:\Projects\DokerExample
mvn clean package
```

### 2. Run the Application
```bash
mvn spring-boot:run
```

### 3. Access the Application
Open your browser and visit:
- **Live Endpoint**: http://localhost:8080/api/live
- **Dead Endpoint**: http://localhost:8080/api/dead
- **Health Check**: http://localhost:8080/actuator/health

---

## 📁 Project Structure Explained

```
DokerExample/
│
├── src/
│   ├── main/
│   │   ├── java/com/example/
│   │   │   ├── DemoApplication.java
│   │   │   │   └── Spring Boot application entry point
│   │   │   │   └── Annotated with @SpringBootApplication
│   │   │   │   └── Contains main() method
│   │   │   │
│   │   │   └── controller/
│   │   │       └── HealthController.java
│   │   │           └── REST API controller
│   │   │           └── @RestController annotation
│   │   │           └── Two endpoints: /api/live and /api/dead
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │           └── Server configuration
│   │           └── Logging levels
│   │           └── Actuator settings
│   │
│   └── test/
│       └── java/com/example/
│           ├── DemoApplicationTest.java
│           │   └── Basic context load test
│           │
│           └── controller/
│               └── HealthControllerTest.java
│                   └── Unit tests for endpoints
│                   └── Tests HTTP status codes
│                   └── Tests response JSON
│
├── pom.xml                  # Maven configuration
├── Dockerfile               # Docker image definition
├── docker-compose.yml       # Docker Compose orchestration
├── .env.example            # Environment variables template
├── mvnw.cmd                # Maven wrapper (Windows)
├── README.md               # Full documentation
├── QUICKSTART.md          # Quick reference
└── SETUP_SUMMARY.md       # Setup information
```

---

## 🔌 API Endpoints Documentation

### Endpoint 1: Live Check (Health Status)
```
GET /api/live
```

**Description**: Simulates a live application health check that always returns success.

**Response**: `200 OK`
```json
{
  "status": "UP",
  "message": "Application is alive and running",
  "timestamp": "2024-02-23T14:30:45.123",
  "service": "Demo Spring Boot Service"
}
```

**Use Case**: 
- Kubernetes liveness probe
- Load balancer health checks
- Application monitoring

---

### Endpoint 2: Dead (Service Unavailable)
```
GET /api/dead
```

**Description**: Intentionally returns service unavailable status.

**Response**: `503 Service Unavailable`
```json
{
  "status": "DOWN",
  "message": "Service is currently unavailable",
  "timestamp": "2024-02-23T14:30:45.123",
  "error_code": "SERVICE_UNAVAILABLE"
}
```

**Use Case**:
- Test error handling in client applications
- Simulate service degradation
- Test circuit breakers and retries

---

### Endpoint 3: Spring Boot Actuator Health
```
GET /actuator/health
```

**Response**: `200 OK`
```json
{
  "status": "UP",
  "components": {
    "db": {
      "status": "UP"
    },
    "diskSpace": {
      "status": "UP"
    },
    "livenessState": {
      "status": "UP"
    },
    "readinessState": {
      "status": "UP"
    }
  }
}
```

---

## 🛠️ Configuration Files

### application.properties
Located at: `src/main/resources/application.properties`

```properties
# Application name
spring.application.name=docker-example

# Server configuration
server.port=8080
server.servlet.context-path=/

# Logging
logging.level.root=INFO
logging.level.com.example=DEBUG

# Actuator (Spring Boot monitoring)
management.endpoints.web.exposure.include=health,info
management.endpoint.health.show-details=always
management.health.livenessState.enabled=true
management.health.readinessState.enabled=true
```

### Docker Configuration
Located at: `Dockerfile`

```dockerfile
FROM eclipse-temurin:21-jdk-jammy
WORKDIR /app
COPY target/docker-example-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

---

## 📦 Dependencies

### Core Dependencies

| Dependency | Version | Purpose |
|-----------|---------|---------|
| spring-boot-starter-parent | 3.2.0 | Spring Boot parent POM |
| spring-boot-starter-web | 3.2.0 | Web MVC, REST APIs |
| spring-boot-starter-actuator | 3.2.0 | Health checks, monitoring |
| spring-boot-starter-test | 3.2.0 | Testing (JUnit 5, Mockito) |
| lombok | Latest | Reduce boilerplate code |

### Java Version
- **JDK 21** (Latest LTS)

---

## 🧪 Testing

### Run All Tests
```bash
mvn test
```

### Run Specific Test Class
```bash
mvn test -Dtest=HealthControllerTest
```

### Test Results
The project includes two test classes:

1. **DemoApplicationTest.java**
   - Tests that application context loads successfully
   - Basic sanity check

2. **HealthControllerTest.java**
   - Tests live endpoint returns 200 OK
   - Tests dead endpoint returns 503 Service Unavailable
   - Validates JSON response structure

---

## 🐳 Docker & Containerization

### Build Docker Image

```bash
# Step 1: Build JAR
mvn clean package

# Step 2: Build Docker image
docker build -t docker-example:latest .

# Step 3: Run container
docker run -p 8080:8080 docker-example:latest
```

### Run with Docker Compose

```bash
# Build and run
docker-compose up --build

# Run in background
docker-compose up -d --build

# Stop containers
docker-compose down
```

### Docker Compose Features
- Automatic health checks
- Port mapping (8080:8080)
- Memory limits (512MB)
- Auto-restart policy
- Environment variable support

---

## 🔧 Common Tasks

### Change Server Port
Edit `src/main/resources/application.properties`:
```properties
server.port=9090
```

### Increase Debug Logging
```properties
logging.level.com.example=DEBUG
logging.level.org.springframework.web=DEBUG
```

### Add a New Endpoint

Edit `src/main/java/com/example/controller/HealthController.java`:

```java
@GetMapping("/status")
public ResponseEntity<Map<String, String>> status() {
    Map<String, String> response = new HashMap<>();
    response.put("status", "RUNNING");
    response.put("timestamp", LocalDateTime.now().toString());
    return ResponseEntity.ok(response);
}
```

Test it:
```bash
curl http://localhost:8080/api/status
```

### Create a New Controller

Create file: `src/main/java/com/example/controller/DemoController.java`

```java
package com.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/demo")
public class DemoController {
    
    @GetMapping("/hello")
    public String hello() {
        return "Hello, World!";
    }
}
```

---

## 🐛 Troubleshooting

### Issue: "Port 8080 is already in use"
```bash
# Find process using port 8080
netstat -ano | findstr :8080

# Kill the process (Windows)
taskkill /PID <PID> /F

# Or change port in application.properties
server.port=8081
```

### Issue: "Java 21 not found"
```bash
# Check Java version
java -version

# Set JAVA_HOME if needed
set JAVA_HOME=C:\Program Files\Java\jdk-21

# Verify Maven uses correct Java
mvn -version
```

### Issue: "Maven not found"
```bash
# Check Maven
mvn -version

# If not installed, download from:
# https://maven.apache.org/download.cgi

# Or use Maven wrapper
mvnw.cmd clean package
```

### Issue: "Dependencies download failed"
```bash
# Force update dependencies
mvn clean -U

# Clear local Maven cache
mvn dependency:purge-local-repository
```

### Issue: "Docker build fails"
```bash
# Ensure JAR is built first
mvn clean package

# Verify Docker is running
docker --version

# Check Dockerfile location
dir Dockerfile
```

---

## 📊 Project Metrics

| Metric | Value |
|--------|-------|
| Java Version | 21 |
| Spring Boot Version | 3.2.0 |
| Build Tool | Maven 3.8.1+ |
| Test Framework | JUnit 5 |
| Code Coverage Tool | (Optional: JaCoCo) |
| API Endpoints | 2 (+ 1 Actuator) |
| Test Classes | 2 |
| Dependencies | 5 |

---

## 📚 Useful Resources

- **Spring Boot Documentation**: https://spring.io/projects/spring-boot
- **Java 21 Features**: https://www.oracle.com/java/technologies/javase/jdk21-doc.html
- **Maven Guide**: https://maven.apache.org/guides/
- **Docker Documentation**: https://docs.docker.com/
- **Spring Actuator**: https://spring.io/guides/gs/actuator-service/

---

## 🚢 Deployment Options

### 1. Local Development
```bash
mvn spring-boot:run
```

### 2. JAR Deployment
```bash
java -jar target/docker-example-1.0.0.jar
```

### 3. Docker Container
```bash
docker run -p 8080:8080 docker-example:latest
```

### 4. Kubernetes
```yaml
apiVersion: apps/v1
kind: Deployment
metadata:
  name: docker-example
spec:
  replicas: 2
  template:
    spec:
      containers:
      - name: app
        image: docker-example:latest
        ports:
        - containerPort: 8080
        livenessProbe:
          httpGet:
            path: /api/live
            port: 8080
```

### 5. Cloud Platforms
- **AWS Elastic Beanstalk**: Deploy JAR or Docker image
- **Azure App Service**: Deploy JAR or Docker
- **Google Cloud Run**: Deploy Docker image
- **Heroku**: Deploy JAR with Procfile

---

## 📝 Next Steps

1. **Add Database Integration**
   ```xml
   <dependency>
       <groupId>org.springframework.boot</groupId>
       <artifactId>spring-boot-starter-data-jpa</artifactId>
   </dependency>
   <dependency>
       <groupId>com.h2database</groupId>
       <artifactId>h2</artifactId>
   </dependency>
   ```

2. **Add Security**
   ```xml
   <dependency>
       <groupId>org.springframework.boot</groupId>
       <artifactId>spring-boot-starter-security</artifactId>
   </dependency>
   ```

3. **Add API Documentation (Swagger)**
   ```xml
   <dependency>
       <groupId>org.springdoc</groupId>
       <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
       <version>2.0.0</version>
   </dependency>
   ```

4. **Add Caching**
   ```xml
   <dependency>
       <groupId>org.springframework.boot</groupId>
       <artifactId>spring-boot-starter-cache</artifactId>
   </dependency>
   ```

5. **Add Monitoring (Micrometer)**
   ```xml
   <dependency>
       <groupId>io.micrometer</groupId>
       <artifactId>micrometer-registry-prometheus</artifactId>
   </dependency>
   ```

---

## ✅ Checklist

- [x] Spring Boot 3.2.0 configured
- [x] Java 21 configured
- [x] Maven POM setup
- [x] REST endpoints created (live, dead)
- [x] Spring Boot Actuator enabled
- [x] Unit tests written
- [x] Docker configuration
- [x] Docker Compose setup
- [x] Documentation complete
- [x] Environment configuration example
- [x] Ready for development

---

**Last Updated**: February 23, 2026  
**Status**: ✅ Production Ready

