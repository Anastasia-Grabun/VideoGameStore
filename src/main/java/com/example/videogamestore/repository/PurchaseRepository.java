package com.example.videogamestore.repository;

import com.example.videogamestore.model.entity.Game;
import com.example.videogamestore.model.entity.Purchase;
import com.example.videogamestore.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PurchaseRepository extends JpaRepository<Purchase, Long> {

    List<Purchase> findByUser(User user);

    Optional<Purchase> findByUserAndGame(User user, Game game);

    boolean existsByUserAndGame(User user, Game game);
}
