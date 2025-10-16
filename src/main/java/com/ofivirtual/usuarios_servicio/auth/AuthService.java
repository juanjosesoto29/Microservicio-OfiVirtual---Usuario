package com.ofivirtual.usuarios_servicio.auth;

import com.ofivirtual.usuarios_servicio.dto.AuthDto.*;
import com.ofivirtual.usuarios_servicio.users.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service @RequiredArgsConstructor
public class AuthService {
  private final UserRepository repo;
  private final JwtUtil jwt;
  private final PasswordEncoder encoder;

  public UserDto register(RegisterRequest r) {
    if (!r.password().equals(r.confirmPassword()))
      throw new IllegalArgumentException("Las contraseñas no coinciden");

    if (repo.existsByEmail(r.email()))
      throw new IllegalArgumentException("El correo ya está registrado");

    var user = repo.save(User.builder()
      .nombreCompleto(r.nombreCompleto())
      .email(r.email())
      .telefono(r.telefono())
      .passwordHash(encoder.encode(r.password()))
      .build());

    return new UserDto(user.getId(), user.getNombreCompleto(), user.getEmail(), user.getTelefono());
  }

  public LoginResponse login(LoginRequest r) {
    var user = repo.findByEmail(r.email())
      .orElseThrow(() -> new IllegalArgumentException("Credenciales inválidas"));
    if (!encoder.matches(r.password(), user.getPasswordHash()))
      throw new IllegalArgumentException("Credenciales inválidas");
    var token = jwt.generate(user.getEmail());
    return new LoginResponse(token, "Bearer");
  }
}