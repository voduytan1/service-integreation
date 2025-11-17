package com.example.film.service;

import com.example.film.grpc.FilmStatsServiceGrpc;
import com.example.film.grpc.CountRequest;
import com.example.film.grpc.CountResponse;
import com.example.film.repository.FilmRepository;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService

public class GrpcFilmService extends FilmStatsServiceGrpc.FilmStatsServiceImplBase {
    private final FilmRepository filmRepository;

    public GrpcFilmService(FilmRepository filmRepository) {
        this.filmRepository = filmRepository;
    }

    @Override
    public void countFilms(CountRequest request, StreamObserver<CountResponse> responseObserver) {
        long filmCount = filmRepository.count();

        CountResponse response = CountResponse.newBuilder()
                .setTotalCount(filmCount)
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
