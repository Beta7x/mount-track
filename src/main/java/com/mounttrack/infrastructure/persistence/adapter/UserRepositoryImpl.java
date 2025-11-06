package com.mounttrack.infrastructure.persistence.adapter;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Repository;

import com.mounttrack.domain.entity.User;
import com.mounttrack.domain.repository.UserRepository;
import com.mounttrack.infrastructure.persistence.entity.UserEntity;
import com.mounttrack.infrastructure.persistence.mapper.UserMapper;
import com.mounttrack.infrastructure.persistence.repository.UserJpaRepository;

@Repository
public class UserRepositoryImpl implements UserRepository {
  private final UserJpaRepository userJpaRepository;

  public UserRepositoryImpl(UserJpaRepository userJpaRepository) {
    this.userJpaRepository = userJpaRepository;
  }

  @Override
  public User save(User user) {
    UserEntity saved = userJpaRepository.save(UserMapper.toEntity(user));
    return UserMapper.toDomain(saved);
  }

  @Override
  public Optional<User> findById(UUID id) {
    return userJpaRepository.findById(id)
        .map(UserMapper::toDomain);
  }

  @Override
  public Optional<User> findByEmail(String email) {
    return userJpaRepository.findByEmail(email)
        .map(UserMapper::toDomain);
  }
}
