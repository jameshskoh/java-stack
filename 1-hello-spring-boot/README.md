# hello-spring-boot

A Spring Boot web app with one endpoint, as a starting point for POCs that need a running service.

Run every command from this folder.

## Run on this machine

Needs Maven and JDK 25 or later. For daily development:

```bash
mvn spring-boot:run
curl localhost:8080    # Hello world! (from another terminal)
```

Or build the jar and run that:

```bash
mvn package
java -jar target/hello-spring-boot-1.0.0.jar
```

## Run in Docker

Needs a running Docker with BuildKit (buildx). Maven and the JDK come from the build image.

```bash
docker build -f deploy/Dockerfile -t hello-spring-boot .
docker run --rm -p 8080:8080 hello-spring-boot
curl localhost:8080    # Hello world! (from another terminal)
```
