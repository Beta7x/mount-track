package com.mounttrack.presentation.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TripController {

  @GetMapping("/api/health")
  public String healthCheck() {
    return "MountTrack API is running";
  }
}
