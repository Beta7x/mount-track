package com.mounttrack.domain.entity;

import java.util.UUID;

public class Mountain {
  private UUID id;
  private String name;
  private String location;
  private int elevation;
  private String difficulty;

  public Mountain(UUID id, String name, String location, int elevation, String difficulty) {
    this.id = id;
    this.name = name;
    this.location = location;
    this.elevation = elevation;
    this.difficulty = difficulty;
  }
}
