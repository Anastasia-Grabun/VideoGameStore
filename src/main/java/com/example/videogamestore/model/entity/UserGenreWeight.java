package com.example.videogamestore.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "user_genre_weights",
        uniqueConstraints = {
                @UniqueConstraint(name = "uq_ugw_user_genre", columnNames = {"user_id", "genre_id"})
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserGenreWeight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // BIGSERIAL
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "genre_id", nullable = false)
    private Genre genre;

    @Column(nullable = false)
    private Integer weight;
}
