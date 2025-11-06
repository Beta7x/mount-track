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
@Table(name = "rentals")
public class RentalEntity {

  @Id
  @GeneratedValue
  @Column(columnDefinition = "UUID")
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "user_id", nullable = false)
  private UserEntity user;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "equipment_id", nullable = false)
  private EquipmentEntity equipment;

  private LocalDate startDate;
  private LocalDate endDate;
  private double totalPrice;
  private String status;

  public RentalEntity() {
  }

  public RentalEntity(UUID id, UserEntity user, EquipmentEntity equipment, LocalDate startDate, LocalDate endDate,
      double totalPrice, String status) {
    this.id = id;
    this.user = user;
    this.equipment = equipment;
    this.startDate = startDate;
    this.endDate = endDate;
    this.totalPrice = totalPrice;
    this.status = status;
  }
}
