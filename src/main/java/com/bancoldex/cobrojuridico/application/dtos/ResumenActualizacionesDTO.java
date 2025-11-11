/*
 * Decompiled with CFR 0.152.
 */
package com.bancoldex.cobrojuridico.application.dtos;

import java.time.LocalDateTime;
import java.util.List;

public class ResumenActualizacionesDTO {
    private int totalCasosModificados;
    private LocalDateTime fechaConsulta;
    private List<CasoActualizadoDTO> casosActualizados;

    public int getTotalCasosModificados() {
        return this.totalCasosModificados;
    }

    public void setTotalCasosModificados(int totalCasosModificados) {
        this.totalCasosModificados = totalCasosModificados;
    }

    public LocalDateTime getFechaConsulta() {
        return this.fechaConsulta;
    }

    public void setFechaConsulta(LocalDateTime fechaConsulta) {
        this.fechaConsulta = fechaConsulta;
    }

    public List<CasoActualizadoDTO> getCasosActualizados() {
        return this.casosActualizados;
    }

    public void setCasosActualizados(List<CasoActualizadoDTO> casosActualizados) {
        this.casosActualizados = casosActualizados;
    }

    public static class CasoActualizadoDTO {
        private String idCaso;
        private String nombreContraparte;
        private String nombreAbogado;
        private LocalDateTime fechaUltimaModificacion;
        private String usuarioModificacion;
        private List<String> etapasModificadas;
        private int totalCamposModificados;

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

        public List<String> getEtapasModificadas() {
            return this.etapasModificadas;
        }

        public void setEtapasModificadas(List<String> etapasModificadas) {
            this.etapasModificadas = etapasModificadas;
        }

        public int getTotalCamposModificados() {
            return this.totalCamposModificados;
        }

        public void setTotalCamposModificados(int totalCamposModificados) {
            this.totalCamposModificados = totalCamposModificados;
        }
    }
}

