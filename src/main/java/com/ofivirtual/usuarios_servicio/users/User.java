package com.ofivirtual.usuarios_servicio.users;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity @Table(name="users", uniqueConstraints=@UniqueConstraint(columnNames="email"))
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class User {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
  private Long id;

  @Column(nullable=false, length=80)
  private String nombreCompleto;

  @Column(nullable=false, unique=true)
  private String email;

  @Column(nullable=false, length=20)
  private String telefono;

  @Column(nullable=false)
  private String passwordHash;

  @Builder.Default
  private Instant createdAt = Instant.now();
}