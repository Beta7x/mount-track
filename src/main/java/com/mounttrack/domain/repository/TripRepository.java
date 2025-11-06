package com.mounttrack.domain.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.mounttrack.domain.entity.Trip;

public interface TripRepository {
  Trip save(Trip trip);

  List<Trip> findAll();

  Optional<Trip> findById(UUID id);
}
