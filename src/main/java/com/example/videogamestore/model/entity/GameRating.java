package com.example.videogamestore.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "games_ratings",
        uniqueConstraints = {
                @UniqueConstraint(name = "uq_ratings_user_game", columnNames = {"user_id", "game_id"})
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GameRating {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // BIGSERIAL
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "game_id", nullable = false)
    private Game game;

    @Column(nullable = false)
    private Integer value; // 1–5, CHECK в БД
}
