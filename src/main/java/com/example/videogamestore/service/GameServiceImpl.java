package com.example.videogamestore.service;

import com.example.videogamestore.dto.CreateGameRequest;
import com.example.videogamestore.dto.GameDto;
import com.example.videogamestore.exception.NotFoundException;
import com.example.videogamestore.mapper.GameMapper;
import com.example.videogamestore.model.entity.Game;
import com.example.videogamestore.model.entity.User;
import com.example.videogamestore.repository.GameRepository;
import com.example.videogamestore.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class GameServiceImpl implements GameService {

    private final GameRepository gameRepository;
    private final UserRepository userRepository;
    private final GameMapper gameMapper;

    @Override
    public GameDto createGame(CreateGameRequest request) {
        User developer = userRepository.findById(request.getDeveloperId())
                .orElseThrow(() -> new NotFoundException("Developer not found"));

        Game game = Game.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .price(request.getPrice())
                .coverImageUrl(request.getCoverImageUrl())
                .developer(developer)
                .averageRating(5.0)
                .createdAt(LocalDateTime.now())
                .build();

        Game saved = gameRepository.save(game);
        return gameMapper.toDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public GameDto getGameById(Long id) {
        Game game = gameRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Game not found"));
        return gameMapper.toDto(game);
    }

    @Override
    @Transactional(readOnly = true)
    public List<GameDto> getAllGames() {
        return gameRepository.findAll()
                .stream()
                .map(gameMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<GameDto> searchByTitle(String title) {
        return gameRepository.findByTitleContainingIgnoreCase(title)
                .stream()
                .map(gameMapper::toDto)
                .toList();
    }
}
