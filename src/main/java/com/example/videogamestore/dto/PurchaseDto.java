package com.example.videogamestore.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class PurchaseDto {

    private Long id;
    private Long userId;
    private Long gameId;
    private String gameTitle;
    private BigDecimal priceAtPurchase;
    private LocalDateTime purchaseDate;
}
