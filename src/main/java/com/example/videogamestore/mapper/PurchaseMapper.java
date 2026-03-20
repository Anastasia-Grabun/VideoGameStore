package com.example.videogamestore.mapper;

import com.example.videogamestore.dto.PurchaseDto;
import com.example.videogamestore.model.entity.Purchase;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PurchaseMapper {

    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "gameId", source = "game.id")
    @Mapping(target = "gameTitle", source = "game.title")
    PurchaseDto toDto(Purchase entity);
}
