package com.bancoldex.cobrojuridico.application.dtos;

import java.time.LocalDate;

public class ExportCasosFilterDTO {
    private String numCaso;
    private String grupo;
    private String jurisdiccion;
    private String estadoInventario;
    private String abogadoExterno;
    private String abogadoInterno;
    private String borrador;
    private LocalDate fechaEnvioAbogadoExternoDesde;
    private LocalDate fechaEnvioAbogadoExternoHasta;

    public String getNumCaso() {
        return numCaso;
    }

    public void setNumCaso(String numCaso) {
        this.numCaso = numCaso;
    }

    public String getGrupo() {
        return grupo;
    }

    public void setGrupo(String grupo) {
        this.grupo = grupo;
    }

    public String getJurisdiccion() {
        return jurisdiccion;
    }

    public void setJurisdiccion(String jurisdiccion) {
        this.jurisdiccion = jurisdiccion;
    }

    public String getEstadoInventario() {
        return estadoInventario;
    }

    public void setEstadoInventario(String estadoInventario) {
        this.estadoInventario = estadoInventario;
    }

    public String getAbogadoExterno() {
        return abogadoExterno;
    }

    public void setAbogadoExterno(String abogadoExterno) {
        this.abogadoExterno = abogadoExterno;
    }

    public String getAbogadoInterno() {
        return abogadoInterno;
    }

    public void setAbogadoInterno(String abogadoInterno) {
        this.abogadoInterno = abogadoInterno;
    }

    public String getBorrador() {
        return borrador;
    }

    public void setBorrador(String borrador) {
        this.borrador = borrador;
    }

    public LocalDate getFechaEnvioAbogadoExternoDesde() {
        return fechaEnvioAbogadoExternoDesde;
    }

    public void setFechaEnvioAbogadoExternoDesde(LocalDate fechaEnvioAbogadoExternoDesde) {
        this.fechaEnvioAbogadoExternoDesde = fechaEnvioAbogadoExternoDesde;
    }

    public LocalDate getFechaEnvioAbogadoExternoHasta() {
        return fechaEnvioAbogadoExternoHasta;
    }

    public void setFechaEnvioAbogadoExternoHasta(LocalDate fechaEnvioAbogadoExternoHasta) {
        this.fechaEnvioAbogadoExternoHasta = fechaEnvioAbogadoExternoHasta;
    }
}