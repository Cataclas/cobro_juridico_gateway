/*
 * Decompiled with CFR 0.152.
 */
package com.bancoldex.cobrojuridico.application.dtos;

public class CampoConValorDTO {
    private String idCampoEtapa;
    private String nombreCampo;
    private String tipoDato;
    private Integer longitudMaxima;
    private String valoresPermitidos;
    private String obligatorio;
    private Integer orden;
    private String tamanioInput;
    private String rolResponsable;
    private String idValor;
    private String valor;

    public String getIdCampoEtapa() {
        return this.idCampoEtapa;
    }

    public void setIdCampoEtapa(String idCampoEtapa) {
        this.idCampoEtapa = idCampoEtapa;
    }

    public String getNombreCampo() {
        return this.nombreCampo;
    }

    public void setNombreCampo(String nombreCampo) {
        this.nombreCampo = nombreCampo;
    }

    public String getTipoDato() {
        return this.tipoDato;
    }

    public void setTipoDato(String tipoDato) {
        this.tipoDato = tipoDato;
    }

    public Integer getLongitudMaxima() {
        return this.longitudMaxima;
    }

    public void setLongitudMaxima(Integer longitudMaxima) {
        this.longitudMaxima = longitudMaxima;
    }

    public String getValoresPermitidos() {
        return this.valoresPermitidos;
    }

    public void setValoresPermitidos(String valoresPermitidos) {
        this.valoresPermitidos = valoresPermitidos;
    }

    public String getObligatorio() {
        return this.obligatorio;
    }

    public void setObligatorio(String obligatorio) {
        this.obligatorio = obligatorio;
    }

    public Integer getOrden() {
        return this.orden;
    }

    public void setOrden(Integer orden) {
        this.orden = orden;
    }

    public String getTamanioInput() {
        return this.tamanioInput;
    }

    public void setTamanioInput(String tamanioInput) {
        this.tamanioInput = tamanioInput;
    }

    public String getRolResponsable() {
        return this.rolResponsable;
    }

    public void setRolResponsable(String rolResponsable) {
        this.rolResponsable = rolResponsable;
    }

    public String getIdValor() {
        return this.idValor;
    }

    public void setIdValor(String idValor) {
        this.idValor = idValor;
    }

    public String getValor() {
        return this.valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }
}

