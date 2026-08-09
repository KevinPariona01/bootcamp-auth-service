package com.bank.auth.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UserTest {

  @Test
  void shouldBuildUser() {

    User user =
      User.builder()
        .id("1")
        .username("kevin")
        .password("123456")
        .role("ADMIN")
        .build();

    assertEquals("1", user.getId());
    assertEquals("kevin", user.getUsername());
    assertEquals("123456", user.getPassword());
    assertEquals("ADMIN", user.getRole());
  }

  @Test
  void shouldUseSettersAndGetters() {

    User user = new User();

    user.setId("2");
    user.setUsername("john");
    user.setPassword("password");
    user.setRole("USER");

    assertEquals("2", user.getId());
    assertEquals("john", user.getUsername());
    assertEquals("password", user.getPassword());
    assertEquals("USER", user.getRole());
  }

  @Test
  void shouldUseAllArgsConstructor() {

    User user =
      new User(
        "3",
        "mike",
        "secret",
        "ADMIN");

    assertEquals("3", user.getId());
    assertEquals("mike", user.getUsername());
    assertEquals("secret", user.getPassword());
    assertEquals("ADMIN", user.getRole());
  }

  @Test
  void shouldVerifyEqualsAndHashCode() {

    User user1 =
      User.builder()
        .id("1")
        .username("kevin")
        .password("123456")
        .role("ADMIN")
        .build();

    User user2 =
      User.builder()
        .id("1")
        .username("kevin")
        .password("123456")
        .role("ADMIN")
        .build();

    assertEquals(user1, user2);
    assertEquals(user1.hashCode(), user2.hashCode());
  }

  @Test
  void shouldGenerateToString() {

    User user =
      User.builder()
        .id("1")
        .username("kevin")
        .password("123456")
        .role("ADMIN")
        .build();

    assertNotNull(user.toString());
    assertTrue(user.toString().contains("kevin"));
  }
}