/*
 * Decompiled with CFR 0.152.
 */
package com.bancoldex.cobrojuridico.application.dtos;

public class TipoProcesoDTO {
    private String idTipoProceso;
    private String nombreTipoProceso;
    private String descripcion;

    public String getIdTipoProceso() {
        return this.idTipoProceso;
    }

    public void setIdTipoProceso(String idTipoProceso) {
        this.idTipoProceso = idTipoProceso;
    }

    public String getNombreTipoProceso() {
        return this.nombreTipoProceso;
    }

    public void setNombreTipoProceso(String nombreTipoProceso) {
        this.nombreTipoProceso = nombreTipoProceso;
    }

    public String getDescripcion() {
        return this.descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}

