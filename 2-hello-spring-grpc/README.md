# hello-spring-grpc

A Spring Boot app that serves a gRPC method on port 9090 and calls it with its own gRPC client. `GET /` on port 8080 makes that call and returns the reply.

Run every command from this folder.

## Run on this machine

Needs Maven and JDK 25 or later. For daily development:

```bash
mvn spring-boot:run
curl localhost:8080    # Hello gRPC! (from another terminal)
```

Or build the jar and run that:

```bash
mvn package
java -jar target/hello-spring-grpc-1.0.0.jar
```

## Run in Docker

Needs a running Docker with BuildKit (buildx). Maven and the JDK come from the build image.

```bash
docker build -f deploy/Dockerfile -t hello-spring-grpc .
docker run --rm -p 8080:8080 -p 9090:9090 hello-spring-grpc
curl localhost:8080    # Hello gRPC! (from another terminal)
```

## Call the gRPC service directly

With the app running either way, and [grpcurl](https://github.com/fullstorydev/grpcurl) installed:

```bash
grpcurl -plaintext -proto src/main/proto/hello.proto localhost:9090 hello.Hello/SayHello
```
