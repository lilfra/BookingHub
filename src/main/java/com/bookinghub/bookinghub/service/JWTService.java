package com.bookinghub.bookinghub.service;


import com.bookinghub.bookinghub.entity.Utente;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;

@Service
public class JWTService {

    private final SecretKey key;
    private final long expirationMs;

    public JWTService(@Value("${jwt.secret}") String secret, @Value("${jwt.expiration-ms}") long expirationMs) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.expirationMs = expirationMs;
    }

    public String generateToken(Utente utente) {
        Instant now = Instant.now();
        Instant expiry = now.plusMillis(expirationMs);

        return Jwts.builder()
                .subject(utente.getId().toString())
                .claim("email", utente.getEmail())
                .claim("ruolo", utente.getRuolo().name())
                .issuedAt(Date.from(now))
                .expiration(Date.from(expiry))
                .signWith(key)
                .compact();
    }

    private Claims parseClaims(String token) {
        JwtParserBuilder parserBuilder = Jwts.parser().verifyWith(key);
        JwtParser parser = parserBuilder.build();
        return parser.parseSignedClaims(token).getPayload();
    }

    public boolean isTokenValid(String token) {
        Claims claims;

        try {
            claims = parseClaims(token);
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }

        Date expiry = claims.getExpiration();
        Date now = Date.from(Instant.now());

        if(expiry == null)
            return false;

        int confronto = expiry.compareTo(now);

        return confronto > 0;
    }

    public Long extractUserId(String token) {
        Claims claims;

        try {
            claims = parseClaims(token);
        } catch (JwtException | IllegalArgumentException e) {
            return null;
        }

        String id = claims.getSubject();

        if( id == null)
            return null;

        return Long.parseLong(id);
    }

    public String extractRole(String token) {
        Claims claims;

        try {
            claims = parseClaims(token);
        } catch (JwtException | IllegalArgumentException e) {
            return null;
        }

        return claims.get("ruolo", String.class);
    }

}
