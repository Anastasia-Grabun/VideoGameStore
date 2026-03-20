package com.example.videogamestore.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class GameDto {

    private Long id;
    private String title;
    private String description;
    private BigDecimal price;
    private String coverImageUrl;
    private Double averageRating;
    private Long developerId;
    private LocalDateTime createdAt;

    // на будущее
    private List<String> genres;
    private List<String> tags;
}
