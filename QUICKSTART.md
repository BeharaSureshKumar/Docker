# Quick Start Guide - Spring Boot Project

## Prerequisites
- Java 21 JDK installed
- Maven 3.8.1 or higher
- Docker (optional, for containerization)

## Quick Start

### 1. Build the Project
```bash
mvn clean package
```

### 2. Run the Application
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### 3. Test the Endpoints

#### Check if service is alive:
```bash
curl http://localhost:8080/api/live
```

Expected response (200 OK):
```json
{
  "status": "UP",
  "message": "Application is alive and running",
  "timestamp": "2024-02-23T14:30:45.123",
  "service": "Demo Spring Boot Service"
}
```

#### Check the dead endpoint:
```bash
curl http://localhost:8080/api/dead
```

Expected response (503 Service Unavailable):
```json
{
  "status": "DOWN",
  "message": "Service is currently unavailable",
  "timestamp": "2024-02-23T14:30:45.123",
  "error_code": "SERVICE_UNAVAILABLE"
}
```

#### Check application health (Spring Boot Actuator):
```bash
curl http://localhost:8080/actuator/health
```

### 4. Docker Build & Run (Optional)

Build the Docker image:
```bash
mvn clean package
docker build -t docker-example:latest .
```

Run with Docker:
```bash
docker run -p 8080:8080 docker-example:latest
```

Or use Docker Compose:
```bash
docker-compose up --build
```

## Project Structure

```
DokerExample/
├── src/
│   ├── main/
│   │   ├── java/com/example/
│   │   │   ├── DemoApplication.java
│   │   │   └── controller/
│   │   │       └── HealthController.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── application.yml
│   └── test/
├── pom.xml
├── Dockerfile
├── docker-compose.yml
├── README.md
└── QUICKSTART.md (this file)
```

## Key Technologies

- **Spring Boot 3.2.0** - Latest production-ready Spring Boot
- **Java 21** - Latest LTS Java version with improved performance
- **Spring Web** - REST API support
- **Spring Boot Actuator** - Monitoring and health checks
- **Lombok** - Reduce boilerplate code
- **Maven** - Build and dependency management

## Development

### Run Tests
```bash
mvn test
```

### Clean Build
```bash
mvn clean
```

### View Dependencies
```bash
mvn dependency:tree
```

## Customization

### Change Server Port
Edit `src/main/resources/application.properties`:
```properties
server.port=9090
```

### Change Log Level
Edit `src/main/resources/application.properties`:
```properties
logging.level.com.example=DEBUG
```

### Add New Endpoints
Edit `src/main/java/com/example/controller/HealthController.java` or create a new controller.

## Troubleshooting

### Port Already in Use
If port 8080 is already in use, change it in `application.properties`:
```properties
server.port=8081
```

### Java Version Error
Ensure Java 21 is installed:
```bash
java -version
```

### Maven Issues
Clear Maven cache:
```bash
mvn clean -DskipTests
```

## Next Steps

1. Add database support (JPA/Hibernate)
2. Add security (Spring Security)
3. Add API documentation (Springdoc OpenAPI/Swagger)
4. Add caching (Spring Cache)
5. Deploy to cloud (AWS, Azure, GCP)

---

For more information, see `README.md`

