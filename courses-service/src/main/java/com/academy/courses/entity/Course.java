package com.academy.courses.entity;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity @Table(name="courses")
public class Course extends PanacheEntityBase {
  @Id public UUID id;
  @Column(nullable=false,length=120) public String title;
  @Column(nullable=false, precision=8, scale=2) public BigDecimal price;
  @Column(nullable=false,length=12) public String status; // DRAFT|PUBLISHED
  @Column(name="instructor_id") public UUID instructorId;
  @Column(name="asset_url",length=2000) public String assetUrl;
  @Column(name="created_at") public Instant createdAt;
  @PrePersist void pre(){ if(id==null) id=UUID.randomUUID(); if(createdAt==null) createdAt=Instant.now(); }
}
