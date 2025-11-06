package com.mounttrack.infrastructure.persistence.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mounttrack.infrastructure.persistence.entity.TripEntity;

public interface TripJpaRepository extends JpaRepository<TripEntity, UUID> {
}
