package com.example;

import com.example.proto.HelloGrpc.HelloBlockingStub;
import com.example.proto.HelloRequest;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.grpc.client.ImportGrpcClients;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@ImportGrpcClients(target = "hello", types = HelloBlockingStub.class)
public class Main {

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }
}

@RestController
class HelloController {

    private final HelloBlockingStub hello;

    HelloController(HelloBlockingStub hello) {
        this.hello = hello;
    }

    // Calls HelloService over the network, through the "hello" channel in application.properties.
    @GetMapping("/")
    String hello() {
        return hello.sayHello(HelloRequest.getDefaultInstance()).getMessage();
    }
}
