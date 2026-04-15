FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/employee-salary-app-1.0.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]