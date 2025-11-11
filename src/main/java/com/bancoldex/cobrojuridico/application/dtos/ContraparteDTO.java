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
@Schema(description="Datos de contraparte")
public class ContraparteDTO {
    @Schema(description="ID de la contraparte")
    private String idContraparte;
    @Schema(description="Tipo de identificaci\u00f3n")
    private String tipoIdentificacion;
    @Schema(description="N\u00famero de identificaci\u00f3n")
    private String numIdentificacion;
    @Schema(description="Raz\u00f3n social")
    private String razonSocial;
    @Schema(description="Nombre completo")
    private String nombreCompleto;

    public String getIdContraparte() {
        return this.idContraparte;
    }

    public void setIdContraparte(String idContraparte) {
        this.idContraparte = idContraparte;
    }

    public String getTipoIdentificacion() {
        return this.tipoIdentificacion;
    }

    public void setTipoIdentificacion(String tipoIdentificacion) {
        this.tipoIdentificacion = tipoIdentificacion;
    }

    public String getNumIdentificacion() {
        return this.numIdentificacion;
    }

    public void setNumIdentificacion(String numIdentificacion) {
        this.numIdentificacion = numIdentificacion;
    }

    public String getRazonSocial() {
        return this.razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getNombreCompleto() {
        return this.nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }
}

