package com.provatopia.provatopia.domain.model;

import java.util.List;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity(name = "plans")
public class PlanEntity {
  
  @Id @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  private String title;

  private String price;

  private String description;

  private List<String> features;

  private Boolean recommended;
}
