package com.example.videogamestore.controller;

import com.example.videogamestore.dto.PurchaseDto;
import com.example.videogamestore.service.PurchaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/purchases")
@RequiredArgsConstructor
public class PurchaseController {

    private final PurchaseService purchaseService;

    @PostMapping("/{userId}/games/{gameId}")
    public ResponseEntity<PurchaseDto> purchaseGame(@PathVariable Long userId,
                                                    @PathVariable Long gameId) {
        return ResponseEntity.ok(purchaseService.purchaseGame(userId, gameId));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<PurchaseDto>> getUserPurchases(@PathVariable Long userId) {
        return ResponseEntity.ok(purchaseService.getUserPurchases(userId));
    }
}
