package com.example.grpc_gradle_demo.service;
import org.springframework.grpc.server.service.GrpcService;

import com.example.demo.GreetingRequest;
import com.example.demo.GreetingResponse;
import com.example.demo.GreetingServiceGrpc;

import io.grpc.stub.StreamObserver;

@GrpcService
public class MessageService extends GreetingServiceGrpc.GreetingServiceImplBase {
  @Override
  public void greeting(GreetingRequest request, StreamObserver<GreetingResponse> responseObserver) {
    String message = request.getMessage();
    System.out.println("Received message: "+message);

    GreetingResponse response = GreetingResponse.newBuilder().setMesaage("Received your "+message+". Hello from server").build();

    responseObserver.onNext(response);
    responseObserver.onCompleted();
  }


}

