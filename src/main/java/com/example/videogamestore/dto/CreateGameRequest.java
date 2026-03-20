package com.example.videogamestore.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class CreateGameRequest {

    @NotBlank
    @Size(min = 2, max = 200)
    private String title;

    @Size(max = 5000)
    private String description;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal price;

    private String coverImageUrl;

    @NotNull
    private Long developerId;

    private List<String> genres; // имена жанров, пока простая модель
}
