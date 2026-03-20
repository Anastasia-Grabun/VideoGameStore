package com.example.videogamestore.model.entity;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GameGenreId implements Serializable {

    private Long gameId;
    private Long genreId;
}
