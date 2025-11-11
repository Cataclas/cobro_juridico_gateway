/*
 * Decompiled with CFR 0.152.
 */
package com.bancoldex.cobrojuridico.application.dtos;

public class DocumentoEtapaDTO {
    private String idDocumentoEtapa;
    private String nombreDocumento;
    private String tipoDocumento;
    private String urlS3;
    private Long tamanioArchivo;
    private Integer version;

    public String getIdDocumentoEtapa() {
        return this.idDocumentoEtapa;
    }

    public void setIdDocumentoEtapa(String idDocumentoEtapa) {
        this.idDocumentoEtapa = idDocumentoEtapa;
    }

    public String getNombreDocumento() {
        return this.nombreDocumento;
    }

    public void setNombreDocumento(String nombreDocumento) {
        this.nombreDocumento = nombreDocumento;
    }

    public String getTipoDocumento() {
        return this.tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getUrlS3() {
        return this.urlS3;
    }

    public void setUrlS3(String urlS3) {
        this.urlS3 = urlS3;
    }

    public Long getTamanioArchivo() {
        return this.tamanioArchivo;
    }

    public void setTamanioArchivo(Long tamanioArchivo) {
        this.tamanioArchivo = tamanioArchivo;
    }

    public Integer getVersion() {
        return this.version;
    }

    public void setVersion(Integer version) {
        this.version = version;
    }
}

