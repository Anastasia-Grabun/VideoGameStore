package com.example.videogamestore.service;

import com.example.videogamestore.dto.PurchaseDto;
import com.example.videogamestore.exception.NotFoundException;
import com.example.videogamestore.mapper.PurchaseMapper;
import com.example.videogamestore.model.entity.Game;
import com.example.videogamestore.model.entity.Purchase;
import com.example.videogamestore.model.entity.User;
import com.example.videogamestore.model.entity.WishlistItem;
import com.example.videogamestore.repository.GameRepository;
import com.example.videogamestore.repository.PurchaseRepository;
import com.example.videogamestore.repository.UserRepository;
import com.example.videogamestore.repository.WishlistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PurchaseServiceImpl implements PurchaseService {

    private final PurchaseRepository purchaseRepository;
    private final UserRepository userRepository;
    private final GameRepository gameRepository;
    private final WishlistRepository wishlistRepository;
    private final PurchaseMapper purchaseMapper;

    @Override
    public PurchaseDto purchaseGame(Long userId, Long gameId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));
        Game game = gameRepository.findById(gameId)
                .orElseThrow(() -> new NotFoundException("Game not found"));

        if (purchaseRepository.existsByUserAndGame(user, game)) {
            throw new IllegalStateException("Game already purchased");
        }

        BigDecimal price = game.getPrice();
        if (user.getBalance().compareTo(price) < 0) {
            throw new IllegalStateException("Not enough balance");
        }

        user.setBalance(user.getBalance().subtract(price));

        Purchase purchase = Purchase.builder()
                .user(user)
                .game(game)
                .purchaseDate(LocalDateTime.now())
                .priceAtPurchase(price)
                .build();

        Purchase saved = purchaseRepository.save(purchase);

        wishlistRepository.findByUserAndGame(user, game)
                .ifPresent(wishlistRepository::delete);

        return purchaseMapper.toDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PurchaseDto> getUserPurchases(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));

        return purchaseRepository.findByUser(user)
                .stream()
                .map(purchaseMapper::toDto)
                .toList();
    }
}
