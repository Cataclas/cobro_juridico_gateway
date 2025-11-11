/*
 * Decompiled with CFR 0.152.
 */
package com.bancoldex.cobrojuridico.domain.entities;

import java.time.LocalDateTime;

public class UserSession {
    private String userId;
    private String email;
    private String token;
    private String applicationToken;
    private LocalDateTime expiresAt;
    private boolean active;

    public UserSession() {
    }

    public UserSession(String userId, String email, String token) {
        this.userId = userId;
        this.email = email;
        this.token = token;
        this.active = true;
        this.expiresAt = LocalDateTime.now().plusHours(1L);
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getToken() {
        return this.token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getApplicationToken() {
        return this.applicationToken;
    }

    public void setApplicationToken(String applicationToken) {
        this.applicationToken = applicationToken;
    }

    public LocalDateTime getExpiresAt() {
        return this.expiresAt;
    }

    public void setExpiresAt(LocalDateTime expiresAt) {
        this.expiresAt = expiresAt;
    }

    public boolean isActive() {
        return this.active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean isExpired() {
        return LocalDateTime.now().isAfter(this.expiresAt);
    }
}

