package com.provatopia.provatopia.application.useCase;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.provatopia.provatopia.domain.model.UserEntity;
import com.provatopia.provatopia.domain.repository.UserRepository;
import com.provatopia.provatopia.infrastructure.adapters.error.UserFoundException;

@Service()
public class CreateUserUseCase {

  @Autowired
  private UserRepository userRepository;
  
  public UserEntity execute(UserEntity userEntity) {
    this.userRepository.findByEmail(userEntity.getEmail()).ifPresent((user) -> {
      throw new UserFoundException();
    });;

    return this.userRepository.save(userEntity);
  }
}
