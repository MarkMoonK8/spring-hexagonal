package com.example.spring.hexagonal.application.service;


import com.example.spring.hexagonal.application.config.JwtProperties;
import com.example.spring.hexagonal.application.port.in.ValidateTokenUseCase;
import com.example.spring.hexagonal.domain.service.JwtTokenService;
import io.jsonwebtoken.Claims;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ValidateTokenService implements ValidateTokenUseCase {

    private final JwtTokenService jwtTokenService;
    private final JwtProperties properties;

    @Override
    public Optional<Claims> validate(String token) {
        try {
            Claims claims = jwtTokenService.parseAndValidate(token, properties.getIssuer(), properties.getSecret());
            return Optional.of(claims);
        } catch (Exception ex) {
            return Optional.empty();
        }
    }
}
