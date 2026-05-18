package com.chiflepop.security;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    private static final String SECRET_KEY =
            "chiflepopsecretkeychiflepopsecretkey12345";

    private final Key key =
            Keys.hmacShaKeyFor(SECRET_KEY.getBytes());

    // GENERAR TOKEN
    public String generateToken(String email, String rol) {

        return Jwts.builder()
                .setSubject(email)

                // GUARDAR ROL
                .claim("rol", rol)

                .setIssuedAt(new Date())
                .setExpiration(
                        new Date(System.currentTimeMillis() + 86400000)
                )
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    // EXTRAER EMAIL
    public String extractUsername(String token) {

        return extractAllClaims(token)
                .getSubject();
    }

    // EXTRAER ROL
    public String extractRol(String token) {

        return extractAllClaims(token)
                .get("rol", String.class);
    }

    // EXTRAER TODOS LOS CLAIMS
    private Claims extractAllClaims(String token) {

        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // VALIDAR TOKEN
    public boolean isTokenValid(String token) {

        try {

            extractAllClaims(token);
            return true;

        } catch (Exception e) {

            return false;
        }
    }
}