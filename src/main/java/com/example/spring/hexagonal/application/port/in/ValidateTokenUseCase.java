package com.example.spring.hexagonal.application.port.in;

import io.jsonwebtoken.Claims;

import java.util.Optional;

public interface ValidateTokenUseCase {
    Optional<Claims> validate(String token);
}
