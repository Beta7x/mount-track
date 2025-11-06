package com.mounttrack.domain.entity;

import java.util.UUID;

public class TripRegistration {
  private UUID id;
  private UUID userId;
  private UUID tripId;
  private String status;
  private String paymentStatus;

  public TripRegistration(UUID id, UUID userId, UUID tripId, String status, String paymentStatus) {
    this.id = id;
    this.userId = userId;
    this.tripId = tripId;
    this.status = status;
    this.paymentStatus = paymentStatus;
  }
}
