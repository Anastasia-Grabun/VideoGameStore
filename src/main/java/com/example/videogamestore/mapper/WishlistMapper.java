package com.example.videogamestore.mapper;

import com.example.videogamestore.dto.WishlistItemDto;
import com.example.videogamestore.model.entity.WishlistItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface WishlistMapper {

    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "gameId", source = "game.id")
    @Mapping(target = "gameTitle", source = "game.title")
    @Mapping(target = "coverImageUrl", source = "game.coverImageUrl")
    @Mapping(target = "addedAt", ignore = true)
    WishlistItemDto toDto(WishlistItem entity);
}
