# hello-world

Plain Java with no framework: the smallest project that builds a runnable jar and a Docker image.

Run every command from this folder.

## Run on this machine

Needs Maven and JDK 25 or later.

```bash
mvn package
java -jar target/hello-world-1.0.0.jar Jimmy    # Hello, Jimmy!
```

## Run in Docker

Needs a running Docker with BuildKit (buildx). Maven and the JDK come from the build image.

```bash
docker build -f deploy/Dockerfile -t hello-world .
docker run --rm hello-world Jimmy    # Hello, Jimmy!
```
