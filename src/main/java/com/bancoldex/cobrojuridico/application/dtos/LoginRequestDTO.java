/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.constraints.Email
 *  jakarta.validation.constraints.NotBlank
 */
package com.bancoldex.cobrojuridico.application.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class LoginRequestDTO {
    @NotBlank(message="El email es obligatorio")
    @Email(message="El email debe tener un formato v\u00e1lido")
    private @NotBlank(message="El email es obligatorio") @Email(message="El email debe tener un formato v\u00e1lido") String email;
    @NotBlank(message="La contrase\u00f1a es obligatoria")
    private @NotBlank(message="La contrase\u00f1a es obligatoria") String password;

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}

