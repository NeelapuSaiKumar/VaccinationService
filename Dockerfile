# Use base image with Java
FROM openjdk:17-jdk-slim

# Set working directory inside container
WORKDIR /app

# Copy your jar into the container
COPY target/*.jar app.jar

# Command to run the jar
ENTRYPOINT ["java", "-jar", "app.jar"]
