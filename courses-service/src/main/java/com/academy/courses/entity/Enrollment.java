package com.academy.courses.entity;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity @Table(name="enrollments", uniqueConstraints=@UniqueConstraint(columnNames={"user_id","course_id"}))
public class Enrollment extends PanacheEntityBase {
  @Id public UUID id;
  @Column(name="user_id") public UUID userId;
  @Column(name="course_id") public UUID courseId;
  @Column(name="enrolled_at") public Instant enrolledAt;
  @PrePersist void pre(){ if(id==null) id=UUID.randomUUID(); if(enrolledAt==null) enrolledAt=Instant.now(); }
}
