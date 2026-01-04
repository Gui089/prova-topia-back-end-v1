package com.provatopia.provatopia.domain.model;

import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.validator.constraints.Length;

import jakarta.annotation.Nullable;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Data
@Entity(name = "users")
public class UserEntity {
  
  @Id @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;
  
  @NotBlank()
  private String name;

  @NotBlank()
  private String username;
  
  @NotBlank()
  @Email()
  private String email;

  @NotBlank()
  @Length(min = 8, max = 100)
  private String password;

  @Nullable()
  private String avatar;

  @ManyToOne()
  @JoinColumn(name = "plan_id")
  private PlanEntity plan;

  @CreationTimestamp
  private LocalDateTime createdAt;
}
