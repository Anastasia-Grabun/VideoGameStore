package com.example.videogamestore.repository;

import com.example.videogamestore.model.entity.Game;
import com.example.videogamestore.model.entity.User;
import com.example.videogamestore.model.entity.WishlistItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WishlistRepository extends JpaRepository<WishlistItem, Long> {

    List<WishlistItem> findByUser(User user);

    Optional<WishlistItem> findByUserAndGame(User user, Game game);

    boolean existsByUserAndGame(User user, Game game);
}
