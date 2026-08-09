package com.bank.auth.security;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;

public class JwtServiceTest {

  private JwtService jwtService;

  @BeforeEach
  void setUp() {

    jwtService = new JwtService();

    ReflectionTestUtils.setField(
      jwtService,
      "secret",
      "mySuperSecretKeyForJwtTestingMustBeAtLeast32Characters");

    ReflectionTestUtils.setField(
      jwtService,
      "expiration",
      3600000L);
  }

  @Test
  void shouldGenerateToken() {

    String token =
      jwtService.generateToken(
        "kevin");

    assertNotNull(token);
    assertFalse(token.isEmpty());
  }

  @Test
  void shouldValidateValidToken() {

    String token =
      jwtService.generateToken(
        "kevin");

    assertTrue(
      jwtService.validateToken(token));
  }

  @Test
  void shouldReturnFalseForInvalidToken() {

    assertFalse(
      jwtService.validateToken(
        "invalid-token"));
  }

  @Test
  void shouldExtractUsername() {

    String token =
      jwtService.generateToken(
        "kevin");

    String username =
      jwtService.extractUsername(
        token);

    assertEquals(
      "kevin",
      username);
  }
}