package com.bank.auth.controller;

import com.bank.auth.dto.LoginRequest;
import com.bank.auth.dto.LoginResponse;
import com.bank.auth.security.AuthService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AuthControllerTest {

  @Mock
  private AuthService authService;

  @InjectMocks
  private AuthController controller;

  @Test
  void shouldLogin() {

    LoginRequest request =
      new LoginRequest(
        "kevin",
        "123456");

    LoginResponse response =
      LoginResponse.builder()
        .token("jwt-token")
        .build();

    when(authService.login(request))
      .thenReturn(
        Mono.just(response));

    StepVerifier.create(
        controller.login(request))
      .assertNext(result ->
        assertEquals(
          "jwt-token",
          result.getToken()))
      .verifyComplete();
  }
}