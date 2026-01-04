package com.provatopia.provatopia.infrastructure.adapters.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.provatopia.provatopia.application.useCase.CreateUserUseCase;
import com.provatopia.provatopia.domain.model.UserEntity;

import jakarta.validation.Valid;

@RestController()
@RequestMapping("/user")
public class UserController {
  
  @Autowired
  private CreateUserUseCase createUserUseCase;

  @PostMapping("")
  public ResponseEntity<Object> createUser(@Valid @RequestBody UserEntity userEntity) {
    try {
      var result = this.createUserUseCase.execute(userEntity);
      return ResponseEntity.ok().body(result);
    } catch(Exception e) {
      return ResponseEntity.badRequest().body(e.getMessage());
    }
  }
}
