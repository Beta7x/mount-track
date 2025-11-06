package com.mounttrack.domain.entity;

import java.util.UUID;

public class Payment {
  private UUID id;
  private UUID userId;
  private UUID refId; // tripRegistrationId or rentalId
  private double amount;
  private String paymentType; // TRIP / RENTAL
  private String status; // PENDING, PAIN, FAILED

  public Payment(UUID id, UUID userId, UUID refId, double amount, String paymentType, String status) {
    this.id = id;
    this.userId = userId;
    this.refId = refId;
    this.amount = amount;
    this.paymentType = paymentType;
    this.status = status;
  }
}
