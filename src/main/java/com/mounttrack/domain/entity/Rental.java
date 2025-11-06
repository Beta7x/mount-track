package com.mounttrack.domain.entity;

import java.time.LocalDate;
import java.util.UUID;

public class Rental {
  private UUID id;
  private UUID userId;
  private UUID equipmentId;
  private LocalDate startDate;
  private LocalDate endDate;
  private double totalPrice;
  private String status; // ACTIVE, RETURNED, CANCELLED

  public Rental(UUID id, UUID userId, UUID equipmentId, LocalDate startDate, LocalDate endDate, double totalPrice,
      String status) {
    this.id = id;
    this.userId = userId;
    this.equipmentId = equipmentId;
    this.startDate = startDate;
    this.endDate = endDate;
    this.totalPrice = totalPrice;
    this.status = status;
  }
}
