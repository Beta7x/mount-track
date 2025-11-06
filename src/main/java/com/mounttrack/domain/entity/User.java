package com.mounttrack.domain.entity;

import java.time.LocalDateTime;
import java.util.UUID;

public class User {
  private UUID id;
  private String fullName;
  private String email;
  private String password;
  private String role; // USER / ADMIN
  private LocalDateTime createdAt;

  public User(UUID id, String fullName, String email, String password, String role, LocalDateTime createdAt) {
    this.id = id;
    this.fullName = fullName;
    this.email = email;
    this.password = password;
    this.role = role;
    this.createdAt = createdAt;
  }

  public UUID getId() {
    return this.id;
  }

  public String getFullName() {
    return this.fullName;
  }

  public String getEmail() {
    return this.email;
  }

  public String getPassword() {
    return this.password;
  }

  public String getRole() {
    return this.role;
  }

  public LocalDateTime getCreatedAt() {
    return this.createdAt;
  }
}
