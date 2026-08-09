package com.bank.auth.security;

import com.bank.auth.dto.LoginRequest;
import com.bank.auth.dto.LoginResponse;
import com.bank.auth.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class AuthService {

  private final UserRepository repository;

  private final JwtService jwtService;

  public Mono<LoginResponse> login(
    LoginRequest request) {

    return repository
      .findByUsername(
        request.getUsername())
      .filter(user ->
        user.getPassword()
          .equals(
            request.getPassword()))
      .switchIfEmpty(
        Mono.error(
          new RuntimeException(
            "Invalid credentials")))
      .map(user ->
        LoginResponse.builder()
          .token(
            jwtService.generateToken(
              user.getUsername()))
          .build());
  }
}
