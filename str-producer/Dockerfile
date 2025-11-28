# syntax=docker/dockerfile:1
FROM maven:3.9.6-eclipse-temurin-17 AS builder
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -B -DskipTests clean package

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=builder /app/target/*.jar app.jar
EXPOSE 8000
ENV SPRING_KAFKA_BOOTSTRAP_SERVERS=kafka:29092
ENTRYPOINT ["java","-jar","app.jar"]