package com.mounttrack.infrastructure.persistence.mapper;

import com.mounttrack.domain.entity.User;
import com.mounttrack.infrastructure.persistence.entity.UserEntity;

public class UserMapper {
  public static User toDomain(UserEntity entity) {
    return new User(
        entity.getId(),
        entity.getFullName(),
        entity.getEmail(),
        entity.getPassword(),
        entity.getRole(),
        null);
  }

  public static UserEntity toEntity(User user) {
    return new UserEntity(
        user.getId(),
        user.getFullName(),
        user.getEmail(),
        user.getPassword(),
        user.getRole());
  }
}
