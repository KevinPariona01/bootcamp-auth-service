package com.bank.auth.config;

import org.junit.jupiter.api.Test;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class SecurityConfigTest {

  private final SecurityConfig securityConfig =
    new SecurityConfig();

  @Test
  void shouldCreateSecurityFilterChain() {

    ServerHttpSecurity http =
      ServerHttpSecurity.http();

    SecurityWebFilterChain chain =
      securityConfig.springSecurityFilterChain(
        http);

    assertNotNull(chain);
  }
}