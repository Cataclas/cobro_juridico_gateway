/*
 * Decompiled with CFR 0.152.
 */
package com.bancoldex.cobrojuridico.application.dtos;

import com.bancoldex.cobrojuridico.application.dtos.CampoConValorDTO;
import com.bancoldex.cobrojuridico.application.dtos.DocumentoEtapaDTO;
import java.time.LocalDate;
import java.util.List;

public class EtapaConCamposDTO {
    private String idEtapaCaso;
    private String idEtapasTipoProceso;
    private String nombreEtapa;
    private Integer orden;
    private Integer duracionDias;
    private LocalDate fecInicio;
    private LocalDate fecFin;
    private LocalDate fecVencimiento;
    private String estado;
    private String observacion;
    private List<CampoConValorDTO> campos;
    private List<DocumentoEtapaDTO> documentos;

    public String getIdEtapaCaso() {
        return this.idEtapaCaso;
    }

    public void setIdEtapaCaso(String idEtapaCaso) {
        this.idEtapaCaso = idEtapaCaso;
    }

    public String getIdEtapasTipoProceso() {
        return this.idEtapasTipoProceso;
    }

    public void setIdEtapasTipoProceso(String idEtapasTipoProceso) {
        this.idEtapasTipoProceso = idEtapasTipoProceso;
    }

    public String getNombreEtapa() {
        return this.nombreEtapa;
    }

    public void setNombreEtapa(String nombreEtapa) {
        this.nombreEtapa = nombreEtapa;
    }

    public Integer getOrden() {
        return this.orden;
    }

    public void setOrden(Integer orden) {
        this.orden = orden;
    }

    public Integer getDuracionDias() {
        return this.duracionDias;
    }

    public void setDuracionDias(Integer duracionDias) {
        this.duracionDias = duracionDias;
    }

    public LocalDate getFecInicio() {
        return this.fecInicio;
    }

    public void setFecInicio(LocalDate fecInicio) {
        this.fecInicio = fecInicio;
    }

    public LocalDate getFecFin() {
        return this.fecFin;
    }

    public void setFecFin(LocalDate fecFin) {
        this.fecFin = fecFin;
    }

    public LocalDate getFecVencimiento() {
        return this.fecVencimiento;
    }

    public void setFecVencimiento(LocalDate fecVencimiento) {
        this.fecVencimiento = fecVencimiento;
    }

    public String getEstado() {
        return this.estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getObservacion() {
        return this.observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public List<CampoConValorDTO> getCampos() {
        return this.campos;
    }

    public void setCampos(List<CampoConValorDTO> campos) {
        this.campos = campos;
    }

    public List<DocumentoEtapaDTO> getDocumentos() {
        return this.documentos;
    }

    public void setDocumentos(List<DocumentoEtapaDTO> documentos) {
        this.documentos = documentos;
    }
}

