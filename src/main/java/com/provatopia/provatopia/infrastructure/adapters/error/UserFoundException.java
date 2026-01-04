package com.provatopia.provatopia.infrastructure.adapters.error;

public class UserFoundException extends RuntimeException{
  public UserFoundException() {
    super("Usuário já existe");
  }
}