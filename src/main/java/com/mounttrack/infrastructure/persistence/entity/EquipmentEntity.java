package com.mounttrack.infrastructure.persistence.entity;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "equipment")
public class EquipmentEntity {

  @Id
  @GeneratedValue
  @Column(columnDefinition = "UUID")
  private UUID id;

  private String name;
  private int stock;
  private double pricePerDay;

  public EquipmentEntity() {
  }

  public EquipmentEntity(UUID id, String name, int stock, double pricePerDay) {
    this.id = id;
    this.name = name;
    this.stock = stock;
    this.pricePerDay = pricePerDay;
  }
}
