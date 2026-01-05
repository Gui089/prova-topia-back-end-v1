package com.provatopia.provatopia.application.useCase;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.provatopia.provatopia.domain.model.UserEntity;
import com.provatopia.provatopia.domain.repository.UserRepository;
import com.provatopia.provatopia.infrastructure.adapters.error.UserFoundException;

@Service()
public class CreateUserUseCase {

  @Autowired
  private UserRepository userRepository;

  @Autowired 
  private PasswordEncoder passwordEncoder;
  
  public UserEntity execute(UserEntity userEntity) {
    this.userRepository.findByEmail(userEntity.getEmail()).ifPresent((user) -> {
      throw new UserFoundException();
    });;

    var passwordEncoded = this.passwordEncoder.encode(userEntity.getPassword());
    userEntity.setPassword(passwordEncoded);

    return this.userRepository.save(userEntity);
  }
}
