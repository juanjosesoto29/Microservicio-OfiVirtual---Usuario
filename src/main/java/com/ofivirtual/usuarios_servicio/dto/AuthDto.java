package com.ofivirtual.usuarios_servicio.dto;

import jakarta.validation.constraints.*;

public final class AuthDto {

  // ===== Registro =====
  public record RegisterRequest(
    @NotBlank(message="El nombre completo es obligatorio")
    @Size(min=3, max=80, message="El nombre debe tener entre 3 y 80 caracteres")
    String nombreCompleto,

    @NotBlank @Email(message="Correo inválido")
    String email,

    @NotBlank(message="El teléfono es obligatorio")
    @Pattern(regexp="^\\+?\\d{7,15}$", message="Formato de teléfono inválido")
    String telefono,

    @NotBlank @Size(min=8, max=72, message="La contraseña debe tener al menos 8 caracteres")
    String password,

    @NotBlank(message="Debes confirmar tu contraseña")
    String confirmPassword
  ) {}

  // ===== Login =====
  public record LoginRequest(
    @NotBlank @Email String email,
    @NotBlank String password
  ) {}

  // ===== Responses =====
  public record LoginResponse(String accessToken, String tokenType) {}
  public record UserDto(Long id, String nombreCompleto, String email, String telefono) {}

  private AuthDto() {}
}