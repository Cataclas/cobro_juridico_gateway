/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.v3.oas.annotations.media.Schema
 */
package com.bancoldex.cobrojuridico.application.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description="Informaci\u00f3n de trazabilidad de cambios en casos")
public class TrazabilidadCasoDTO {
    @Schema(description="ID de la contraparte")
    private String idContraparte;
    @Schema(description="Nombre de la contraparte")
    private String nombreContraparte;
    @Schema(description="NIT o identificaci\u00f3n de la contraparte")
    private String nitContraparte;
    @Schema(description="Nombre de la etapa modificada")
    private String nombreEtapa;
    @Schema(description="Nombre del abogado que realiz\u00f3 el cambio")
    private String nombreAbogado;
    @Schema(description="Fecha de modificaci\u00f3n")
    private Object fechaModificacion;
    @Schema(description="Tipo de operaci\u00f3n realizada")
    private String tipoOperacion;
    @Schema(description="Nombre del campo modificado")
    private String nombreCampo;
    @Schema(description="Valor anterior del campo")
    private String valorAnterior;
    @Schema(description="Valor nuevo del campo")
    private String valorNuevo;
    @Schema(description="Descripci\u00f3n legible del cambio")
    private String descripcion;

    public String getIdContraparte() {
        return this.idContraparte;
    }

    public void setIdContraparte(String idContraparte) {
        this.idContraparte = idContraparte;
    }

    public String getNombreContraparte() {
        return this.nombreContraparte;
    }

    public void setNombreContraparte(String nombreContraparte) {
        this.nombreContraparte = nombreContraparte;
    }

    public String getNitContraparte() {
        return this.nitContraparte;
    }

    public void setNitContraparte(String nitContraparte) {
        this.nitContraparte = nitContraparte;
    }

    public String getNombreEtapa() {
        return this.nombreEtapa;
    }

    public void setNombreEtapa(String nombreEtapa) {
        this.nombreEtapa = nombreEtapa;
    }

    public String getNombreAbogado() {
        return this.nombreAbogado;
    }

    public void setNombreAbogado(String nombreAbogado) {
        this.nombreAbogado = nombreAbogado;
    }

    public Object getFechaModificacion() {
        return this.fechaModificacion;
    }

    public void setFechaModificacion(Object fechaModificacion) {
        this.fechaModificacion = fechaModificacion;
    }

    public String getTipoOperacion() {
        return this.tipoOperacion;
    }

    public void setTipoOperacion(String tipoOperacion) {
        this.tipoOperacion = tipoOperacion;
    }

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

    public String getDescripcion() {
        return this.descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String generarDescripcion() {
        StringBuilder desc = new StringBuilder();
        desc.append("El caso asociado a la contraparte ");
        desc.append(this.nombreContraparte != null ? this.nombreContraparte : "N/A");
        desc.append(", ha sido modificado en la etapa ");
        desc.append(this.nombreEtapa != null ? this.nombreEtapa : "N/A");
        desc.append(" por el abogado ");
        desc.append(this.nombreAbogado != null ? this.nombreAbogado : "N/A");
        desc.append(". ");
        desc.append(this.fechaModificacion != null ? this.fechaModificacion.toString() : "");
        if (this.nombreCampo != null) {
            desc.append(" - Campo: ").append(this.nombreCampo);
            if (this.valorAnterior != null && this.valorNuevo != null) {
                desc.append(" (").append(this.valorAnterior).append(" \u2192 ").append(this.valorNuevo).append(")");
            }
        }
        return desc.toString();
    }
}

