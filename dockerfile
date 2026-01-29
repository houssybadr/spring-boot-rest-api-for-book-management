FROM eclipse-temurin:21-jdk-alpine
LABEL maintainer="Houssy Badr bad.houssy@gmail.com" \
      version="1.0.0" \
      description="Spring Boot REST API"

COPY ./target/*.jar app.jar
ENTRYPOINT [ "java","-jar","app.jar" ]