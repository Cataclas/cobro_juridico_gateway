/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.jsonwebtoken.Claims
 *  io.jsonwebtoken.Jwts
 *  io.jsonwebtoken.security.Keys
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.stereotype.Component
 */
package com.bancoldex.cobrojuridico.infrastructure.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.security.Key;
import java.util.Date;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class JwtUtil {
    private final SecretKey secretKey;

    public JwtUtil(@Value(value="${spring.security.jwt.secret}") String secret) {
        this.secretKey = Keys.hmacShaKeyFor((byte[])secret.getBytes());
    }

    public boolean validateToken(String token) {
        try {
            Claims claims = (Claims)Jwts.parserBuilder().setSigningKey((Key)this.secretKey).build().parseClaimsJws(token).getBody();
            return !claims.getExpiration().before(new Date());
        }
        catch (Exception e) {
            return false;
        }
    }

    public String getUsernameFromToken(String token) {
        try {
            Claims claims = (Claims)Jwts.parserBuilder().setSigningKey((Key)this.secretKey).build().parseClaimsJws(token).getBody();
            return claims.getSubject();
        }
        catch (Exception e) {
            return null;
        }
    }
}

