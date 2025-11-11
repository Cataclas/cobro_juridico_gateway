/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonInclude
 *  com.fasterxml.jackson.annotation.JsonInclude$Include
 *  io.swagger.v3.oas.annotations.media.Schema
 */
package com.bancoldex.cobrojuridico.application.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

@JsonInclude(value=JsonInclude.Include.NON_NULL)
@Schema(description="Datos de acci\u00f3n legal")
public class AccionLegalDTO {
    private String idAccion;
    private String nombreAccion;

    public String getIdAccion() {
        return this.idAccion;
    }

    public void setIdAccion(String idAccion) {
        this.idAccion = idAccion;
    }

    public String getNombreAccion() {
        return this.nombreAccion;
    }

    public void setNombreAccion(String nombreAccion) {
        this.nombreAccion = nombreAccion;
    }
}

