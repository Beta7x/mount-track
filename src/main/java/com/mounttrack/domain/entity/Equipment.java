package com.mounttrack.domain.entity;

import java.util.UUID;

public class Equipment {
  private UUID id;
  private String name;
  private int stock;
  private double pricePerDay;

  public Equipment(UUID id, String name, int stock, double pricePerDay) {
    this.id = id;
    this.name = name;
    this.stock = stock;
    this.pricePerDay = pricePerDay;
  }

  private UUID geId() {
    return this.id;
  }
}
