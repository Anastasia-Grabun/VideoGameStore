package com.example.videogamestore.service;

import com.example.videogamestore.dto.CreateGameRequest;
import com.example.videogamestore.dto.GameDto;

import java.util.List;

public interface GameService {

    GameDto createGame(CreateGameRequest request);

    GameDto getGameById(Long id);

    List<GameDto> getAllGames();

    List<GameDto> searchByTitle(String title);
}
