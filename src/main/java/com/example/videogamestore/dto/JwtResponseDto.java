package com.example.videogamestore.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class JwtResponseDto {
    private String token;
    private String type;
    private Long id;
    private String username;
    private String role;
}
