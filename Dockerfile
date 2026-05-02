# Use a Maven image with JDK 17
FROM maven:3.8.5-openjdk-17-slim

# Set working directory
WORKDIR /app

# Copy pom.xml and source code
COPY pom.xml .
COPY src ./src

# Build the application
RUN mvn clean package -DskipTests

# Run the application
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "target/library-management-0.0.1-SNAPSHOT.jar"]
