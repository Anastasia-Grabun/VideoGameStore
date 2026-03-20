package com.example.videogamestore.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "game_genre")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GameGenre {

    @EmbeddedId
    private GameGenreId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("gameId")
    @JoinColumn(name = "game_id")
    private Game game;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("genreId")
    @JoinColumn(name = "genre_id")
    private Genre genre;
}
