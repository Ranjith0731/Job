FROM ubuntu:latest
LABEL authors="D G Ranjith kumar"

ENTRYPOINT ["top", "-b"]


# Dockerfile
FROM openjdk:17
VOLUME /tmp
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]
