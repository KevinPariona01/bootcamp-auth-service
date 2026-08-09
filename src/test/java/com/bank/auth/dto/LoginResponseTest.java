package com.bank.auth.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class LoginResponseTest {

  @Test
  void shouldUseBuilder() {

    LoginResponse response =
      LoginResponse.builder()
        .token("jwt-token")
        .build();

    assertEquals(
      "jwt-token",
      response.getToken());
  }

  @Test
  void shouldUseNoArgsConstructorAndSetters() {

    LoginResponse response =
      new LoginResponse();

    response.setToken("jwt-token");

    assertEquals(
      "jwt-token",
      response.getToken());
  }

  @Test
  void shouldUseAllArgsConstructor() {

    LoginResponse response =
      new LoginResponse(
        "jwt-token");

    assertEquals(
      "jwt-token",
      response.getToken());
  }

  @Test
  void shouldVerifyEqualsHashCodeAndToString() {

    LoginResponse response1 =
      new LoginResponse(
        "jwt-token");

    LoginResponse response2 =
      new LoginResponse(
        "jwt-token");

    assertEquals(
      response1,
      response2);

    assertEquals(
      response1.hashCode(),
      response2.hashCode());

    assertNotNull(
      response1.toString());
  }
}