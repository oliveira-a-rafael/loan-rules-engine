FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY target/loan-rules-engine.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
