package com.ofivirtual.usuarios_servicio.config;

import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestControllerAdvice
public class ApiExceptionHandler {

  @ExceptionHandler(IllegalArgumentException.class)
  public ResponseEntity<?> handleIllegalArg(IllegalArgumentException ex){
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
      "error","bad_request",
      "message", ex.getMessage()
    ));
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<?> handleValidation(MethodArgumentNotValidException ex){
    var first = ex.getBindingResult().getFieldErrors().stream().findFirst();
    String message = first.map(f -> f.getField()+": "+f.getDefaultMessage()).orElse("Datos inválidos");
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
      "error","validation_error",
      "message", message
    ));
  }
}
