package com.academy.orders.entity;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity @Table(name="orders", indexes=@Index(name="idx_orders_idemp", columnList="idempotency_key"))
public class Order extends PanacheEntityBase {
  @Id public UUID id;
  @Column(name="user_id") public UUID userId;
  @Column(name="course_id") public UUID courseId;
  @Column(nullable=false, precision=8, scale=2) public BigDecimal amount;
  @Column(nullable=false,length=12) public String status; // PENDING|APPROVED|DECLINED
  @Column(name="idempotency_key", nullable=false, unique=true, length=64) public String idempotencyKey;
  @Column(name="created_at") public Instant createdAt;
  @PrePersist void pre(){ if(id==null) id=UUID.randomUUID(); if(createdAt==null) createdAt=Instant.now(); }
}
