package com.bank.auth.security;

import com.bank.auth.dto.LoginRequest;
import com.bank.auth.dto.LoginResponse;
import com.bank.auth.model.User;
import com.bank.auth.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class AuthServiceTest {

  @Mock
  private UserRepository repository;

  @Mock
  private JwtService jwtService;

  @InjectMocks
  private AuthService authService;

  @Test
  void shouldLoginSuccessfully() {

    LoginRequest request =
      new LoginRequest();

    request.setUsername("kevin");
    request.setPassword("123456");

    User user =
      User.builder()
        .username("kevin")
        .password("123456")
        .build();

    when(repository.findByUsername(
      "kevin"))
      .thenReturn(
        Mono.just(user));

    when(jwtService.generateToken(
      "kevin"))
      .thenReturn(
        "jwt-token");

    StepVerifier.create(
        authService.login(request))
      .assertNext(response -> {

        assertEquals(
          "jwt-token",
          response.getToken());
      })
      .verifyComplete();
  }

  @Test
  void shouldFailWhenPasswordIsInvalid() {

    LoginRequest request =
      new LoginRequest();

    request.setUsername("kevin");
    request.setPassword("wrong-password");

    User user =
      User.builder()
        .username("kevin")
        .password("123456")
        .build();

    when(repository.findByUsername(
      "kevin"))
      .thenReturn(
        Mono.just(user));

    StepVerifier.create(
        authService.login(request))
      .expectErrorMatches(
        error ->
          error instanceof RuntimeException
            && error.getMessage()
            .equals("Invalid credentials"))
      .verify();
  }

  @Test
  void shouldFailWhenUserDoesNotExist() {

    LoginRequest request =
      new LoginRequest();

    request.setUsername("unknown");
    request.setPassword("123456");

    when(repository.findByUsername(
      "unknown"))
      .thenReturn(
        Mono.empty());

    StepVerifier.create(
        authService.login(request))
      .expectErrorMatches(
        error ->
          error instanceof RuntimeException
            && error.getMessage()
            .equals("Invalid credentials"))
      .verify();
  }
}