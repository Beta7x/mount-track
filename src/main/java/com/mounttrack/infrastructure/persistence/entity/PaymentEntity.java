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
@Table(name = "payments")
public class PaymentEntity {

  @Id
  @GeneratedValue
  @Column(columnDefinition = "UUID")
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "user_id", nullable = false)
  private UserEntity user;

  private UUID refId;
  private double amount;
  private String paymentType;
  private String status;

  public PaymentEntity() {
  }

  public PaymentEntity(UUID id, UserEntity user, UUID refId, double amount, String paymentType, String status) {
    this.id = id;
    this.user = user;
    this.refId = refId;
    this.paymentType = paymentType;
    this.status = status;
  }
}
