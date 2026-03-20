package com.example.videogamestore.service;

import com.example.videogamestore.dto.PurchaseDto;

import java.util.List;

public interface PurchaseService {

    PurchaseDto purchaseGame(Long userId, Long gameId);

    List<PurchaseDto> getUserPurchases(Long userId);
}
