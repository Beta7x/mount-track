package com.mounttrack.infrastructure.persistence.entity;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "mountains")
public class MountainEntity {

  @Id
  @GeneratedValue
  @Column(columnDefinition = "UUID")
  private UUID id;

  private String name;
  private String location;
  private int elevation;
  private String difficulty;

  public MountainEntity() {
  }

  public MountainEntity(UUID id, String name, String location, int elevation, String difficulty) {
    this.id = id;
    this.name = name;
    this.location = location;
    this.elevation = elevation;
    this.difficulty = difficulty;
  }
}
