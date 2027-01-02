package com.example;

import com.example.proto.HelloGrpc;
import com.example.proto.HelloReply;
import com.example.proto.HelloRequest;
import io.grpc.stub.StreamObserver;
import org.springframework.grpc.server.service.GrpcService;

@GrpcService
class HelloService extends HelloGrpc.HelloImplBase {

    @Override
    public void sayHello(HelloRequest request, StreamObserver<HelloReply> responses) {
        responses.onNext(HelloReply.newBuilder().setMessage("Hello gRPC!").build());
        responses.onCompleted();
    }
}
