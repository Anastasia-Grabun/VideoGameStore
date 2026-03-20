package com.example.videogamestore.service;

import com.example.videogamestore.dto.WishlistItemDto;

import java.util.List;

public interface WishlistService {

    void addToWishlist(Long userId, Long gameId);

    void removeFromWishlist(Long userId, Long gameId);

    List<WishlistItemDto> getUserWishlist(Long userId);
}
