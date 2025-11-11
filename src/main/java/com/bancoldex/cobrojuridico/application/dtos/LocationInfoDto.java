/*
 * Decompiled with CFR 0.152.
 */
package com.bancoldex.cobrojuridico.application.dtos;

public class LocationInfoDto {
    private String ciudad;
    private String departamento;
    private String pais;

    public LocationInfoDto() {
    }

    public LocationInfoDto(String ciudad, String departamento, String pais) {
        this.ciudad = ciudad;
        this.departamento = departamento;
        this.pais = pais;
    }

    public String getCiudad() {
        return this.ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getDepartamento() {
        return this.departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getPais() {
        return this.pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }
}

