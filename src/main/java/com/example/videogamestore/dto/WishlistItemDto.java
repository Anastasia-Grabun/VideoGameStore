package com.example.videogamestore.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class WishlistItemDto {

    private Long id;
    private Long userId;
    private Long gameId;
    private String gameTitle;
    private String coverImageUrl;
    private LocalDateTime addedAt; // пока можно не сохранять в БД, но поле пригодится
}
