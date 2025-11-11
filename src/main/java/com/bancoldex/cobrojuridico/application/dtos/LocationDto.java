/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 */
package com.bancoldex.cobrojuridico.application.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LocationDto {
    @JsonProperty(value="id")
    private Long id;
    @JsonProperty(value="nombre")
    private String nombre;
    @JsonProperty(value="codigo")
    private String codigo;
    @JsonProperty(value="idPadre")
    private Long idPadre;

    public LocationDto() {
    }

    public LocationDto(Long id, String nombre, String codigo, Long idPadre) {
        this.id = id;
        this.nombre = nombre;
        this.codigo = codigo;
        this.idPadre = idPadre;
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Long getIdPadre() {
        return this.idPadre;
    }

    public void setIdPadre(Long idPadre) {
        this.idPadre = idPadre;
    }
}

