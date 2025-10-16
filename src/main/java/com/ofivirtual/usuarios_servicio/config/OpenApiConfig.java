package com.ofivirtual.usuarios_servicio.config;

import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
  @Bean
  OpenAPI api() {
    return new OpenAPI().info(new Info()
      .title("OfiVirtual - Usuarios/Autenticación API")
      .version("v1")
      .description("Endpoints de autenticación y usuarios (JWT)"));
  }
}
