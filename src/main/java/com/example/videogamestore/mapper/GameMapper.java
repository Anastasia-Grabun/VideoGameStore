package com.example.videogamestore.mapper;

import com.example.videogamestore.dto.GameDto;
import com.example.videogamestore.model.entity.Game;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface GameMapper {

    @Mapping(target = "developerId", source = "developer.id")
    @Mapping(target = "genres", ignore = true) // пока не маппим
    @Mapping(target = "tags", ignore = true)
    GameDto toDto(Game entity);
}
