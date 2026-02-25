FROM eclipse-temurin:21-jdk-jammy

WORKDIR /app

# Copy the JAR file from the build stage
#Copy all the project files to the container and into the
#/app directory here we are copying the jar file from the target directory to the app.jar in the container
COPY target/docker-example-1.0.0.jar app.jar

# Expose port
EXPOSE 8080

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]

