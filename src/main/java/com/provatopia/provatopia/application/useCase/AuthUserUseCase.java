package com.provatopia.provatopia.application.useCase;

import java.time.Duration;
import java.time.Instant;

import javax.naming.AuthenticationException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.provatopia.provatopia.domain.repository.UserRepository;
import com.provatopia.provatopia.infrastructure.adapters.dto.AuthenticateDTO;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

@Service
public class AuthUserUseCase {

  @Value("${spring.token.secret}")
  private String secretKey;

  @Autowired
  private UserRepository userRepository;

  @Autowired
  private PasswordEncoder passwordEncoder;

  public String execute(AuthenticateDTO authenticateDTO) throws AuthenticationException {
    var user = this.userRepository.findByEmail(authenticateDTO.getEmail()).orElseThrow(
        () -> {
          throw new UsernameNotFoundException("User not found");
        });

    var passwordDoesMatches = this.passwordEncoder.matches(authenticateDTO.getPassword(), user.getPassword());

    if (!passwordDoesMatches) {
      throw new AuthenticationException();
    }

    Algorithm algorithm = Algorithm.HMAC256(secretKey);

    var token = JWT.create().withIssuer("provatopia")
        .withSubject(user.getId().toString()).withExpiresAt(Instant.now().plus(Duration.ofHours(2))).sign(algorithm);

    return token;
  }
}
