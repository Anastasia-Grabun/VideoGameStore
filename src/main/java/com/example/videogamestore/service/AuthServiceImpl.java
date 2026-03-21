package com.example.videogamestore.service;

import com.example.videogamestore.dto.JwtResponseDto;
import com.example.videogamestore.dto.LoginRequest;
import com.example.videogamestore.dto.RegisterRequest;
import com.example.videogamestore.dto.UserDto;
import com.example.videogamestore.exception.NotFoundException;
import com.example.videogamestore.model.entity.User;
import com.example.videogamestore.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Override
    public UserDto register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new NotFoundException("Username already taken");
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new NotFoundException("Email already taken");
        }

        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .balance(new BigDecimal("300.00"))
                .role(request.getRole())
                .createdAt(LocalDateTime.now())
                .build();

        User saved = userRepository.save(user);
        return toUserDto(saved);
    }

    @Override
    public JwtResponseDto login(LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new NotFoundException("Invalid username or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new NotFoundException("Invalid username or password");
        }

        String token = jwtService.generateToken(user);

        return JwtResponseDto.builder()
                .token(token)
                .type("Bearer")
                .id(user.getId())
                .username(user.getUsername())
                .role(user.getRole())
                .build();
    }

    private UserDto toUserDto(User user) {
        return UserDto.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .balance(user.getBalance())
                .role(user.getRole())
                .createdAt(user.getCreatedAt())
                .build();
    }
}
