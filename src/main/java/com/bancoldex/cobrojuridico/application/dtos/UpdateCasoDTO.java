/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.validation.Valid
 *  jakarta.validation.constraints.NotBlank
 *  jakarta.validation.constraints.Size
 */
package com.bancoldex.cobrojuridico.application.dtos;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class UpdateCasoDTO {
    @NotBlank(message="El ID del caso es obligatorio")
    private @NotBlank(message="El ID del caso es obligatorio") String idCaso;
    private String grupo;
    private String jurisdiccion;
    private String descripcionActivo;
    private LocalDate fecRadicacionInterna;
    private LocalDate fecEnvioAbogadoExterno;

    private BigDecimal valPretensiones;
    private BigDecimal valProvision;
    private BigDecimal valContingencia;
    private String castigado;
    private String calificacionRiesgo;
    private BigDecimal indice;
    private String observaciones;
    private LocalDate fechaPresentacionDemanda;
    private String abogadoInterno;
    private String borrador;
    @Valid
    private List<CampoActualizacion> campos;

    public String getIdCaso() {
        return this.idCaso;
    }

    public void setIdCaso(String idCaso) {
        this.idCaso = idCaso;
    }

    public String getGrupo() {
        return this.grupo;
    }

    public void setGrupo(String grupo) {
        this.grupo = grupo;
    }

    public String getJurisdiccion() {
        return this.jurisdiccion;
    }

    public void setJurisdiccion(String jurisdiccion) {
        this.jurisdiccion = jurisdiccion;
    }

    public String getDescripcionActivo() {
        return this.descripcionActivo;
    }

    public void setDescripcionActivo(String descripcionActivo) {
        this.descripcionActivo = descripcionActivo;
    }

    public LocalDate getFecRadicacionInterna() {
        return this.fecRadicacionInterna;
    }

    public void setFecRadicacionInterna(LocalDate fecRadicacionInterna) {
        this.fecRadicacionInterna = fecRadicacionInterna;
    }

    public LocalDate getFecEnvioAbogadoExterno() {
        return this.fecEnvioAbogadoExterno;
    }

    public void setFecEnvioAbogadoExterno(LocalDate fecEnvioAbogadoExterno) {
        this.fecEnvioAbogadoExterno = fecEnvioAbogadoExterno;
    }



    public BigDecimal getValPretensiones() {
        return this.valPretensiones;
    }

    public void setValPretensiones(BigDecimal valPretensiones) {
        this.valPretensiones = valPretensiones;
    }

    public BigDecimal getValProvision() {
        return this.valProvision;
    }

    public void setValProvision(BigDecimal valProvision) {
        this.valProvision = valProvision;
    }

    public BigDecimal getValContingencia() {
        return this.valContingencia;
    }

    public void setValContingencia(BigDecimal valContingencia) {
        this.valContingencia = valContingencia;
    }

    public String getCastigado() {
        return this.castigado;
    }

    public void setCastigado(String castigado) {
        this.castigado = castigado;
    }

    public String getCalificacionRiesgo() {
        return this.calificacionRiesgo;
    }

    public void setCalificacionRiesgo(String calificacionRiesgo) {
        this.calificacionRiesgo = calificacionRiesgo;
    }

    public BigDecimal getIndice() {
        return this.indice;
    }

    public void setIndice(BigDecimal indice) {
        this.indice = indice;
    }

    public String getObservaciones() {
        return this.observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public LocalDate getFechaPresentacionDemanda() {
        return this.fechaPresentacionDemanda;
    }

    public void setFechaPresentacionDemanda(LocalDate fechaPresentacionDemanda) {
        this.fechaPresentacionDemanda = fechaPresentacionDemanda;
    }

    public String getAbogadoInterno() {
        return this.abogadoInterno;
    }

    public void setAbogadoInterno(String abogadoInterno) {
        this.abogadoInterno = abogadoInterno;
    }

    public String getBorrador() {
        return this.borrador;
    }

    public void setBorrador(String borrador) {
        this.borrador = borrador;
    }

    public List<CampoActualizacion> getCampos() {
        return this.campos;
    }

    public void setCampos(List<CampoActualizacion> campos) {
        this.campos = campos;
    }

    public static class CampoActualizacion {
        @NotBlank(message="El ID del campo etapa es obligatorio")
        private @NotBlank(message="El ID del campo etapa es obligatorio") String idCampoEtapa;
        @Size(max=1000, message="El valor no puede exceder 1000 caracteres")
        private @Size(max=1000, message="El valor no puede exceder 1000 caracteres") String valor;

        public String getIdCampoEtapa() {
            return this.idCampoEtapa;
        }

        public void setIdCampoEtapa(String idCampoEtapa) {
            this.idCampoEtapa = idCampoEtapa;
        }

        public String getValor() {
            return this.valor;
        }

        public void setValor(String valor) {
            this.valor = valor;
        }
    }
}

