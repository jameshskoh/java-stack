# Build from the project folder: docker build -f deploy/Dockerfile -t hello-spring-grpc .

# Stage 1: JDK plus Maven, builds the jar.
FROM maven:3-eclipse-temurin-25 AS build
WORKDIR /build
COPY pom.xml .
COPY src src
RUN --mount=type=cache,target=/root/.m2 mvn -B package

# Stage 2: only a Java runtime and the jar. No JDK, no Maven.
FROM eclipse-temurin:25-jre
COPY --from=build /build/target/hello-spring-grpc-1.0.0.jar /app/app.jar
USER nobody
EXPOSE 8080 9090
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
