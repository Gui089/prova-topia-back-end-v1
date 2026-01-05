package com.provatopia.provatopia.infrastructure.adapters.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.provatopia.provatopia.application.useCase.AuthUserUseCase;
import com.provatopia.provatopia.infrastructure.adapters.dto.AuthenticateDTO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/login")
public class AuthUserController {

  @Autowired
  private AuthUserUseCase authUserUseCase;
  
  @PostMapping("")
  public ResponseEntity<Object> loginUser(@RequestBody AuthenticateDTO authenticateDTO) {
    try {
      var result =  this.authUserUseCase.execute(authenticateDTO);
      return ResponseEntity.ok().body(result);
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
    }
  }
  
}
