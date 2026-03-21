package com.example.videogamestore.service;

import com.example.videogamestore.model.entity.User;

public interface JwtService {
    String generateToken(User user);
    String extractUsername(String token);
}
