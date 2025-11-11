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
@Schema(description="Datos de contrato")
public class ContratoDTO {
    @Schema(description="ID del contrato")
    private String idContrato;
    @Schema(description="N\u00famero de contrato")
    private String numContrato;
    @Schema(description="Clase de contrato")
    private String claseContrato;

    public String getIdContrato() {
        return this.idContrato;
    }

    public void setIdContrato(String idContrato) {
        this.idContrato = idContrato;
    }

    public String getNumContrato() {
        return this.numContrato;
    }

    public void setNumContrato(String numContrato) {
        this.numContrato = numContrato;
    }

    public String getClaseContrato() {
        return this.claseContrato;
    }

    public void setClaseContrato(String claseContrato) {
        this.claseContrato = claseContrato;
    }
}

