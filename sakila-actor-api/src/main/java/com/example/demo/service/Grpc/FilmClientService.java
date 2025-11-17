package com.example.demo.service.Grpc;

import com.example.demo.grpc.CountRequest;

import com.example.demo.grpc.FilmStatsServiceGrpc;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;

@Service
public class FilmClientService {
    @GrpcClient("film-service")
    private FilmStatsServiceGrpc.FilmStatsServiceBlockingStub stub;

    public long getFilmCount(){
        CountRequest countRequest = CountRequest.newBuilder().build();

        return stub.countFilms(countRequest).getTotalCount();
    }
}
