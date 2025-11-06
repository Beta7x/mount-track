package com.mounttrack.domain.repository;

import java.util.Optional;
import java.util.UUID;

import com.mounttrack.domain.entity.User;

public interface UserRepository {
  User save(User user);

  Optional<User> findById(UUID id);

  Optional<User> findByEmail(String email);
}
