package com.mounttrack.domain.entity;

import java.time.LocalDate;
import java.util.UUID;

public class Trip {
  private UUID id;
  private UUID mountainId;
  private LocalDate startDate;
  private LocalDate endDate;
  private int quota;
  private String status; // OPEN, FULL, FINISHED

  public Trip(UUID id, UUID mountainId, LocalDate startDate, LocalDate endDate, int quota, String status) {
    this.id = id;
    this.mountainId = mountainId;
    this.startDate = startDate;
    this.endDate = endDate;
    this.quota = quota;
    this.status = status;
  }
}
