package com.example.videogamestore.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class UserDto {

    private Long id;
    private String username;
    private String email;
    private BigDecimal balance;
    private String role;
    private LocalDateTime createdAt;
}
