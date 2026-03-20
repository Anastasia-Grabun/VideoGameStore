package com.example.videogamestore.service;

import com.example.videogamestore.dto.WishlistItemDto;
import com.example.videogamestore.exception.NotFoundException;
import com.example.videogamestore.mapper.WishlistMapper;
import com.example.videogamestore.model.entity.Game;
import com.example.videogamestore.model.entity.User;
import com.example.videogamestore.model.entity.WishlistItem;
import com.example.videogamestore.repository.GameRepository;
import com.example.videogamestore.repository.UserRepository;
import com.example.videogamestore.repository.WishlistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class WishlistServiceImpl implements WishlistService {

    private final WishlistRepository wishlistRepository;
    private final UserRepository userRepository;
    private final GameRepository gameRepository;
    private final WishlistMapper wishlistMapper;

    @Override
    public void addToWishlist(Long userId, Long gameId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));
        Game game = gameRepository.findById(gameId)
                .orElseThrow(() -> new NotFoundException("Game not found"));

        boolean exists = wishlistRepository.existsByUserAndGame(user, game);
        if (exists) {
            return; // уже в wishlist — просто игнорируем
        }

        WishlistItem item = WishlistItem.builder()
                .user(user)
                .game(game)
                .build();

        wishlistRepository.save(item);
    }

    @Override
    public void removeFromWishlist(Long userId, Long gameId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));
        Game game = gameRepository.findById(gameId)
                .orElseThrow(() -> new NotFoundException("Game not found"));

        wishlistRepository.findByUserAndGame(user, game)
                .ifPresent(wishlistRepository::delete);
    }

    @Override
    @Transactional(readOnly = true)
    public List<WishlistItemDto> getUserWishlist(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));

        return wishlistRepository.findByUser(user)
                .stream()
                .map(wishlistMapper::toDto)
                .toList();
    }
}
