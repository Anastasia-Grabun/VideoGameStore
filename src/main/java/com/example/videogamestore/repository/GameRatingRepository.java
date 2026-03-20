package com.example.videogamestore.repository;

import com.example.videogamestore.model.entity.Game;
import com.example.videogamestore.model.entity.GameRating;
import com.example.videogamestore.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface GameRatingRepository extends JpaRepository<GameRating, Long> {

    List<GameRating> findByGame(Game game);

    Optional<GameRating> findByUserAndGame(User user, Game game);

    boolean existsByUserAndGame(User user, Game game);
}
