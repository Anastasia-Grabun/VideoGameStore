package com.example.videogamestore.controller;

import com.example.videogamestore.dto.CreateGameRequest;
import com.example.videogamestore.dto.GameDto;
import com.example.videogamestore.service.GameService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/games")
@RequiredArgsConstructor
public class GameController {

    private final GameService gameService;

    @PostMapping
    public ResponseEntity<GameDto> createGame(@RequestBody @Valid CreateGameRequest request) {
        return ResponseEntity.ok(gameService.createGame(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<GameDto> getGame(@PathVariable Long id) {
        return ResponseEntity.ok(gameService.getGameById(id));
    }

    @GetMapping
    public ResponseEntity<List<GameDto>> getGames(
            @RequestParam(required = false) String title
    ) {
        if (title != null && !title.isBlank()) {
            return ResponseEntity.ok(gameService.searchByTitle(title));
        }
        return ResponseEntity.ok(gameService.getAllGames());
    }
}
