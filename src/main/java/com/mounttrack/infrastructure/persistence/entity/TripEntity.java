package com.mounttrack.infrastructure.persistence.entity;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "trips")
public class TripEntity {

  @Id
  @GeneratedValue
  @Column(columnDefinition = "UUID")
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "mountain_id", nullable = false)
  private MountainEntity mountain;

  private LocalDate startDate;
  private LocalDate endDate;
  private int quota;
  private String status;

  public TripEntity() {
  }

  public TripEntity(UUID id, MountainEntity mountain, LocalDate startDate, LocalDate endDate, int quota,
      String status) {
    this.id = id;
    this.mountain = mountain;
    this.startDate = startDate;
    this.endDate = endDate;
    this.quota = quota;
    this.status = status;
  }
}
