# Spring Boot 3 Docker Example

A sample Spring Boot application with Java 21 and Spring Boot 3.

## Features

- **Java 21** - Latest long-term support Java version
- **Spring Boot 3.2.0** - Latest Spring Boot version
- **Spring Web MVC** - REST API support
- **Spring Boot Actuator** - Application monitoring and health checks
- **Lombok** - Reduce boilerplate code
- **Maven** - Build and dependency management

## Project Structure

```
src/
├── main/
│   ├── java/com/example/
│   │   ├── DemoApplication.java       # Main Spring Boot application
│   │   └── controller/
│   │       └── HealthController.java  # REST endpoints
│   └── resources/
│       ├── application.properties      # Properties configuration
│       └── application.yml             # YAML configuration
└── test/                               # Test files
```

## API Endpoints

### Live Endpoint
- **URL**: `GET http://localhost:8080/api/live`
- **Description**: Health check endpoint - returns 200 OK if service is running
- **Response**:
```json
{
  "status": "UP",
  "message": "Application is alive and running",
  "timestamp": "2024-02-23T10:30:00",
  "service": "Demo Spring Boot Service"
}
```

### Dead Endpoint
- **URL**: `GET http://localhost:8080/api/dead`
- **Description**: Service unavailable endpoint - intentionally returns 503
- **Response**:
```json
{
  "status": "DOWN",
  "message": "Service is currently unavailable",
  "timestamp": "2024-02-23T10:30:00",
  "error_code": "SERVICE_UNAVAILABLE"
}
```

## Building the Project

### Prerequisites
- Java 21 JDK
- Maven 3.8.1+

### Build Commands

```bash
# Build the project
mvn clean package

# Run the application
mvn spring-boot:run

# Run tests
mvn test
```

## Running the Application

```bash
# Option 1: Using Maven
mvn spring-boot:run

# Option 2: Using JAR file
java -jar target/docker-example-1.0.0.jar
```

The application will start on `http://localhost:8080`

## Testing the Endpoints

```bash
# Test live endpoint
curl http://localhost:8080/api/live

# Test dead endpoint
curl http://localhost:8080/api/dead

# Check application health (Actuator)
curl http://localhost:8080/actuator/health

# Check application info
curl http://localhost:8080/actuator/info
```

## Dependencies

- **spring-boot-starter-web** - Web and REST API support
- **spring-boot-starter-actuator** - Monitoring and management endpoints
- **lombok** - Boilerplate reduction
- **spring-boot-starter-test** - Testing framework

## Configuration

### Server Port
Change the port in `application.properties` or `application.yml`:
```properties
server.port=8080
```

### Logging Level
Adjust logging in configuration files:
```properties
logging.level.com.example=DEBUG
```

## Docker Deployment

To containerize this application, create a `Dockerfile`:

```dockerfile
FROM eclipse-temurin:21-jdk-jammy
WORKDIR /app
COPY target/docker-example-1.0.0.jar app.jar
EXPOSE 8080
CMD ["java", "-jar", "app.jar"]
```

Build and run:
```bash
docker build -t docker-example:latest .
docker run -p 8080:8080 docker-example:latest
```

## License

MIT

