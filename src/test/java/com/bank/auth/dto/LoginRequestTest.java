package com.bank.auth.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class LoginRequestTest {

  @Test
  void shouldUseNoArgsConstructorAndSetters() {

    LoginRequest request =
      new LoginRequest();

    request.setUsername("kevin");
    request.setPassword("123456");

    assertEquals(
      "kevin",
      request.getUsername());

    assertEquals(
      "123456",
      request.getPassword());
  }

  @Test
  void shouldUseAllArgsConstructor() {

    LoginRequest request =
      new LoginRequest(
        "kevin",
        "123456");

    assertEquals(
      "kevin",
      request.getUsername());

    assertEquals(
      "123456",
      request.getPassword());
  }

  @Test
  void shouldVerifyEqualsHashCodeAndToString() {

    LoginRequest request1 =
      new LoginRequest(
        "kevin",
        "123456");

    LoginRequest request2 =
      new LoginRequest(
        "kevin",
        "123456");

    assertEquals(
      request1,
      request2);

    assertEquals(
      request1.hashCode(),
      request2.hashCode());

    assertNotNull(
      request1.toString());
  }
}