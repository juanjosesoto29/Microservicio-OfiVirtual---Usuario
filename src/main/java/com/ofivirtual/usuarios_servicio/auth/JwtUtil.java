package com.ofivirtual.usuarios_servicio.auth;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {
  private final Key key;
  private final long expMillis;

  public JwtUtil(@Value("${security.jwt.secret}") String secret,
                 @Value("${security.jwt.expiration-minutes}") long expMinutes){
    this.key = Keys.hmacShaKeyFor(secret.getBytes());
    this.expMillis = expMinutes * 60_000;
  }

  public String generate(String subject){
    long now = System.currentTimeMillis();
    return Jwts.builder()
      .setSubject(subject)
      .setIssuedAt(new Date(now))
      .setExpiration(new Date(now + expMillis))
      .signWith(key, SignatureAlgorithm.HS256)
      .compact();
  }

  public String validateAndGetSubject(String token){
    return Jwts.parserBuilder().setSigningKey(key).build()
      .parseClaimsJws(token).getBody().getSubject();
  }
}
