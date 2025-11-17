package com.example.demo.controller;

import com.example.demo.dto.actor.CreateActorRequest;
import com.example.demo.dto.stats.StatsResponse;
import com.example.demo.entity.Actor;
import com.example.demo.service.ActorService;
import com.example.demo.service.Grpc.FilmClientService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/actor")
@Tag(name = "Actor", description = "This is Actor tag")
@Slf4j
public class ActorController {

    private final ActorService actorService;
    private final FilmClientService filmClientService;

    public ActorController(ActorService actorService, FilmClientService filmClientService) {
        this.actorService = actorService;
        this.filmClientService = filmClientService;
    }

    @GetMapping
    public List<Actor> actor(@AuthenticationPrincipal OAuth2User principal){
        log.info(principal.getAttribute("name"));
        return (List<Actor>) actorService.findAll();
    }

    @GetMapping("/stats")
    public StatsResponse  stats(){
        return StatsResponse.builder()
                .actors(actorService.count())
                .films(filmClientService.getFilmCount())
                .build();
    }

    @GetMapping("/{id}")
    public Actor findById(@PathVariable Short id){
        return actorService.findById(id);
    }

    @PostMapping
    public Actor save(@Valid @RequestBody CreateActorRequest dto){
        return actorService.create(dto);
    }

    @PutMapping("/{id}")
    public Actor update(@RequestBody Actor actor,  @PathVariable Short id){
        return actorService.update(id, actor);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Short id){
        actorService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
