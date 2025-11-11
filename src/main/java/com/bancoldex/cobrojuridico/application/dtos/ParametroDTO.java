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
@Schema(description="Par\u00e1metro para lista desplegable")
public class ParametroDTO {
    @Schema(description="Valor del par\u00e1metro", example="ACTIVO")
    private String valor;
    @Schema(description="Descripci\u00f3n del par\u00e1metro", example="Caso en proceso activo")
    private String descripcion;
    @Schema(description="Orden de presentaci\u00f3n", example="1")
    private Integer orden;

    public ParametroDTO() {
    }

    public ParametroDTO(String valor, String descripcion, Integer orden) {
        this.valor = valor;
        this.descripcion = descripcion;
        this.orden = orden;
    }

    public String getValor() {
        return this.valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public String getDescripcion() {
        return this.descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getOrden() {
        return this.orden;
    }

    public void setOrden(Integer orden) {
        this.orden = orden;
    }
}

