package com.example.film.mapper;

import com.example.film.dto.film.FilmCreateRequest;
import com.example.film.dto.film.FilmResponse;
import com.example.film.dto.film.FilmUpdateRequest;
import com.example.film.entity.Film;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface FilmMapper {

    FilmResponse toResponse(Film film);

    @Mapping(target = "lastUpdate", ignore = true)
    @Mapping(target = "filmId", ignore = true)
    Film toEntity(FilmCreateRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "lastUpdate", ignore = true)
    @Mapping(target = "filmId", ignore = true)
    void updateEntity(@MappingTarget Film film, FilmUpdateRequest request);
}