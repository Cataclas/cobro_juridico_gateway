/*
 * Decompiled with CFR 0.152.
 */
package com.bancoldex.cobrojuridico.application.dtos;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CasoFiltrosDTO {
    private String estado;
    private String idAbogadoExterno;
    private String idTipoProceso;
    private String idAccionLegal;
    private LocalDate fechaInicioDesde;
    private LocalDate fechaInicioHasta;
    private String numCaso;
    private BigDecimal valorMinimo;
    private BigDecimal valorMaximo;
    private String nombreContraparte;
    private String documentoContraparte;

    public String getEstado() {
        return this.estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getIdAbogadoExterno() {
        return this.idAbogadoExterno;
    }

    public void setIdAbogadoExterno(String idAbogadoExterno) {
        this.idAbogadoExterno = idAbogadoExterno;
    }

    public String getIdTipoProceso() {
        return this.idTipoProceso;
    }

    public void setIdTipoProceso(String idTipoProceso) {
        this.idTipoProceso = idTipoProceso;
    }

    public String getIdAccionLegal() {
        return this.idAccionLegal;
    }

    public void setIdAccionLegal(String idAccionLegal) {
        this.idAccionLegal = idAccionLegal;
    }

    public LocalDate getFechaInicioDesde() {
        return this.fechaInicioDesde;
    }

    public void setFechaInicioDesde(LocalDate fechaInicioDesde) {
        this.fechaInicioDesde = fechaInicioDesde;
    }

    public LocalDate getFechaInicioHasta() {
        return this.fechaInicioHasta;
    }

    public void setFechaInicioHasta(LocalDate fechaInicioHasta) {
        this.fechaInicioHasta = fechaInicioHasta;
    }

    public String getNumCaso() {
        return this.numCaso;
    }

    public void setNumCaso(String numCaso) {
        this.numCaso = numCaso;
    }

    public BigDecimal getValorMinimo() {
        return this.valorMinimo;
    }

    public void setValorMinimo(BigDecimal valorMinimo) {
        this.valorMinimo = valorMinimo;
    }

    public BigDecimal getValorMaximo() {
        return this.valorMaximo;
    }

    public void setValorMaximo(BigDecimal valorMaximo) {
        this.valorMaximo = valorMaximo;
    }

    public String getNombreContraparte() {
        return this.nombreContraparte;
    }

    public void setNombreContraparte(String nombreContraparte) {
        this.nombreContraparte = nombreContraparte;
    }

    public String getDocumentoContraparte() {
        return this.documentoContraparte;
    }

    public void setDocumentoContraparte(String documentoContraparte) {
        this.documentoContraparte = documentoContraparte;
    }
}

