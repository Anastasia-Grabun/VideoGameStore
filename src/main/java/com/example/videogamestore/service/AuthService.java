package com.example.videogamestore.service;

import com.example.videogamestore.dto.JwtResponseDto;
import com.example.videogamestore.dto.LoginRequest;
import com.example.videogamestore.dto.RegisterRequest;
import com.example.videogamestore.dto.UserDto;

public interface AuthService {
    UserDto register(RegisterRequest request);
    
    JwtResponseDto login(LoginRequest request);
}
