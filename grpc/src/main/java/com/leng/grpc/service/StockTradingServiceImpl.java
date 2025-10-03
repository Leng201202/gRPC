package com.leng.grpc.service;

import java.util.stream.Stream;

import org.springframework.grpc.server.service.GrpcService;
import io.grpc.stub.StreamObserver;
@GrpcService
public class StockTradingServiceImpl extends StockTradingGrpc.StockTradingImplBase {
    // Implement your gRPC service methods here
    public void GetStockPrice(StockRequest req,StreamObserver<StockResponse> respObserver){
        super.GetStockPrice(req, respObserver);
    }   
}
