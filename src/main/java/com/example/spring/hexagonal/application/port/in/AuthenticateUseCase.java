package com.example.spring.hexagonal.application.port.in;

import java.util.Optional;

public interface AuthenticateUseCase {
    Optional<String> authenticate(String email, String password);
}
