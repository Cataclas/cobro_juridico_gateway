/*
 * Decompiled with CFR 0.152.
 */
package com.bancoldex.cobrojuridico.application.dtos;

import java.time.LocalDateTime;
import java.util.List;

public class HistoricoValoresCamposDTO {
    private String idCaso;
    private String nombreContraparte;
    private String nombreAbogado;
    private List<EtapaModificadaDTO> etapasModificadas;

    public String getIdCaso() {
        return this.idCaso;
    }

    public void setIdCaso(String idCaso) {
        this.idCaso = idCaso;
    }

    public String getNombreContraparte() {
        return this.nombreContraparte;
    }

    public void setNombreContraparte(String nombreContraparte) {
        this.nombreContraparte = nombreContraparte;
    }

    public String getNombreAbogado() {
        return this.nombreAbogado;
    }

    public void setNombreAbogado(String nombreAbogado) {
        this.nombreAbogado = nombreAbogado;
    }

    public List<EtapaModificadaDTO> getEtapasModificadas() {
        return this.etapasModificadas;
    }

    public void setEtapasModificadas(List<EtapaModificadaDTO> etapasModificadas) {
        this.etapasModificadas = etapasModificadas;
    }

    public static class CampoModificadoDTO {
        private String nombreCampo;
        private String valorAnterior;
        private String valorNuevo;
        private LocalDateTime fechaCambio;

        public String getNombreCampo() {
            return this.nombreCampo;
        }

        public void setNombreCampo(String nombreCampo) {
            this.nombreCampo = nombreCampo;
        }

        public String getValorAnterior() {
            return this.valorAnterior;
        }

        public void setValorAnterior(String valorAnterior) {
            this.valorAnterior = valorAnterior;
        }

        public String getValorNuevo() {
            return this.valorNuevo;
        }

        public void setValorNuevo(String valorNuevo) {
            this.valorNuevo = valorNuevo;
        }

        public LocalDateTime getFechaCambio() {
            return this.fechaCambio;
        }

        public void setFechaCambio(LocalDateTime fechaCambio) {
            this.fechaCambio = fechaCambio;
        }
    }

    public static class EtapaModificadaDTO {
        private String idEtapa;
        private String nombreEtapa;
        private LocalDateTime fechaUltimaModificacion;
        private String usuarioModificacion;
        private int totalCamposModificados;
        private List<CampoModificadoDTO> camposModificados;

        public String getIdEtapa() {
            return this.idEtapa;
        }

        public void setIdEtapa(String idEtapa) {
            this.idEtapa = idEtapa;
        }

        public String getNombreEtapa() {
            return this.nombreEtapa;
        }

        public void setNombreEtapa(String nombreEtapa) {
            this.nombreEtapa = nombreEtapa;
        }

        public LocalDateTime getFechaUltimaModificacion() {
            return this.fechaUltimaModificacion;
        }

        public void setFechaUltimaModificacion(LocalDateTime fechaUltimaModificacion) {
            this.fechaUltimaModificacion = fechaUltimaModificacion;
        }

        public String getUsuarioModificacion() {
            return this.usuarioModificacion;
        }

        public void setUsuarioModificacion(String usuarioModificacion) {
            this.usuarioModificacion = usuarioModificacion;
        }

        public int getTotalCamposModificados() {
            return this.totalCamposModificados;
        }

        public void setTotalCamposModificados(int totalCamposModificados) {
            this.totalCamposModificados = totalCamposModificados;
        }

        public List<CampoModificadoDTO> getCamposModificados() {
            return this.camposModificados;
        }

        public void setCamposModificados(List<CampoModificadoDTO> camposModificados) {
            this.camposModificados = camposModificados;
        }
    }
}

