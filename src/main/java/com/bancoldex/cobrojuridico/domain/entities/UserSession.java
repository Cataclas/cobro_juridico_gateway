package com.bancoldex.cobrojuridico.domain.entities;

import java.time.LocalDateTime;

/**
 * Entidad de dominio para sesión de usuario.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
public class UserSession {

    private String userId;
    private String email;
    private String token;
    private String applicationToken;
    private LocalDateTime expiresAt;
    private boolean active;

    public UserSession() {}

    public UserSession(String userId, String email, String token) {
        this.userId = userId;
        this.email = email;
        this.token = token;
        this.active = true;
        this.expiresAt = LocalDateTime.now().plusHours(1);
    }

    // Getters y Setters
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public String getApplicationToken() { return applicationToken; }
    public void setApplicationToken(String applicationToken) { this.applicationToken = applicationToken; }

    public LocalDateTime getExpiresAt() { return expiresAt; }
    public void setExpiresAt(LocalDateTime expiresAt) { this.expiresAt = expiresAt; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public boolean isExpired() {
        return LocalDateTime.now().isAfter(expiresAt);
    }
}