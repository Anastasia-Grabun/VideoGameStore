package com.example.videogamestore.repository;

import com.example.videogamestore.model.entity.Game;
import com.example.videogamestore.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GameRepository extends JpaRepository<Game, Long> {

    List<Game> findByTitleContainingIgnoreCase(String title);

    List<Game> findByDeveloper(User developer);
}
