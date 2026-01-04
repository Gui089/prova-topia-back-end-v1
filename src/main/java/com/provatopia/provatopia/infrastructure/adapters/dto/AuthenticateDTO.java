package com.provatopia.provatopia.infrastructure.adapters.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthenticateDTO {
  private String email;
  private String password;
}
