package com.example.videogamestore.controller;

import com.example.videogamestore.dto.WishlistItemDto;
import com.example.videogamestore.service.WishlistService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wishlist")
@RequiredArgsConstructor
public class WishlistController {

    private final WishlistService wishlistService;

    @PostMapping("/{userId}/games/{gameId}")
    public ResponseEntity<Void> addToWishlist(@PathVariable Long userId,
                                              @PathVariable Long gameId) {
        wishlistService.addToWishlist(userId, gameId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{userId}/games/{gameId}")
    public ResponseEntity<Void> removeFromWishlist(@PathVariable Long userId,
                                                   @PathVariable Long gameId) {
        wishlistService.removeFromWishlist(userId, gameId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<WishlistItemDto>> getUserWishlist(@PathVariable Long userId) {
        return ResponseEntity.ok(wishlistService.getUserWishlist(userId));
    }
}
