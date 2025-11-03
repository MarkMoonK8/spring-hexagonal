package com.example.spring.hexagonal.domain.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Service
public class JwtTokenService {

    public String generateToken(String subject, String issuer, int expireMinutes, String secret) {
        Key key = keyFrom(secret);
        Date now = new Date();
        Date exp = new Date(now.getTime() + expireMinutes * 60L * 1000L);
        return Jwts.builder()
                .setSubject(subject)
                .setIssuer(issuer)
                .setIssuedAt(now)
                .setExpiration(exp)
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public Claims parseAndValidate(String token, String expectedIssuer, String secret) {
        Key key = keyFrom(secret);
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .requireIssuer(expectedIssuer)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    private Key keyFrom(String secret) {
        byte[] bytes = secret.getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(bytes);
    }
}
