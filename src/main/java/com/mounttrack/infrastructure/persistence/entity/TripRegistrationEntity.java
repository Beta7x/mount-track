package com.mounttrack.infrastructure.persistence.entity;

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
@Table(name = "trip_registrations")
public class TripRegistrationEntity {

  @Id
  @GeneratedValue
  @Column(columnDefinition = "UUID")
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "user_id", nullable = false)
  private UserEntity user;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "trip_id", nullable = false)
  private TripEntity trip;

  private String status;
  private String paymentStatus;

  public TripRegistrationEntity() {
  }

  public TripRegistrationEntity(UUID id, UserEntity user, TripEntity trip, String status, String paymentStatus) {
    this.id = id;
    this.user = user;
    this.trip = trip;
    this.status = status;
    this.paymentStatus = paymentStatus;
  }
}
