package com.example.videogamestore.repository;

import com.example.videogamestore.model.entity.Genre;
import com.example.videogamestore.model.entity.User;
import com.example.videogamestore.model.entity.UserGenreWeight;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserGenreWeightRepository extends JpaRepository<UserGenreWeight, Long> {

    List<UserGenreWeight> findByUser(User user);

    Optional<UserGenreWeight> findByUserAndGenre(User user, Genre genre);

    boolean existsByUserAndGenre(User user, Genre genre);
}
