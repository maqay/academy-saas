package com.academy.identity.entity;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity @Table(name="users")
public class User extends PanacheEntityBase {
  @Id public UUID id;
  @Column(nullable=false, unique=true, length=200) public String email;
  @Column(name="password_hash", nullable=false, length=200) public String passwordHash;
  @Column(length=200) public String name;
  @Column(nullable=false, length=16) public String role; // STUDENT|INSTRUCTOR|ADMIN
  @Column(name="created_at") public Instant createdAt;
  @PrePersist void pre(){ if(id==null) id = UUID.randomUUID(); if(createdAt==null) createdAt=Instant.now(); }
}
