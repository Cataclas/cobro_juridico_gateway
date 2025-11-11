/*
 * Decompiled with CFR 0.152.
 */
package com.bancoldex.cobrojuridico.application.dtos;

public class CiudadDTO {
    private Long idCiudad;
    private String nombreCiudad;
    private Long idDepartamento;

    public CiudadDTO() {
    }

    public CiudadDTO(Long idCiudad, String nombreCiudad, Long idDepartamento) {
        this.idCiudad = idCiudad;
        this.nombreCiudad = nombreCiudad;
        this.idDepartamento = idDepartamento;
    }

    public Long getIdCiudad() {
        return this.idCiudad;
    }

    public void setIdCiudad(Long idCiudad) {
        this.idCiudad = idCiudad;
    }

    public String getNombreCiudad() {
        return this.nombreCiudad;
    }

    public void setNombreCiudad(String nombreCiudad) {
        this.nombreCiudad = nombreCiudad;
    }

    public Long getIdDepartamento() {
        return this.idDepartamento;
    }

    public void setIdDepartamento(Long idDepartamento) {
        this.idDepartamento = idDepartamento;
    }
}

