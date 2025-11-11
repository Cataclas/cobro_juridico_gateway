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

public class UpdateCasoUnificadoDTO {
    @NotBlank(message="El ID del caso es obligatorio")
    private @NotBlank(message="El ID del caso es obligatorio") String idCaso;
    private String grupo;
    private String jurisdiccion;
    private String descripcionActivo;
    private BigDecimal valPretensiones;
    private BigDecimal valProvision;
    private BigDecimal valContingencia;
    private String castigado;
    private String calificacionRiesgo;
    private BigDecimal indice;
    private String observaciones;
    private String estadoInventario;
    private LocalDate fechaEstadoProceso;
    private LocalDate fechaAdmisionConcursal;
    private String entidadEncargada;
    private String numeroExpediente;
    private BigDecimal valorCertificacionCartera;
    private String juzgadoInicial;
    private String juzgadoActual;
    private String numeroProceso;
    private String estadoRama;
    private String numeroEkogui;
    private LocalDate fechaMandamientoAdmision;
    private LocalDate fechaPresentacionDemanda;
    private String abogadoInterno;
    private String borrador;
    @Valid
    private List<AvalistaDTO> avalistas;
    @Valid
    private List<ContratoDTO> contratos;
    @Valid
    private List<EtapaCasoDTO> etapasConCampos;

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

    public String getEstadoInventario() {
        return this.estadoInventario;
    }

    public void setEstadoInventario(String estadoInventario) {
        this.estadoInventario = estadoInventario;
    }

    public LocalDate getFechaEstadoProceso() {
        return this.fechaEstadoProceso;
    }

    public void setFechaEstadoProceso(LocalDate fechaEstadoProceso) {
        this.fechaEstadoProceso = fechaEstadoProceso;
    }

    public LocalDate getFechaAdmisionConcursal() {
        return this.fechaAdmisionConcursal;
    }

    public void setFechaAdmisionConcursal(LocalDate fechaAdmisionConcursal) {
        this.fechaAdmisionConcursal = fechaAdmisionConcursal;
    }

    public String getEntidadEncargada() {
        return this.entidadEncargada;
    }

    public void setEntidadEncargada(String entidadEncargada) {
        this.entidadEncargada = entidadEncargada;
    }

    public String getNumeroExpediente() {
        return this.numeroExpediente;
    }

    public void setNumeroExpediente(String numeroExpediente) {
        this.numeroExpediente = numeroExpediente;
    }

    public BigDecimal getValorCertificacionCartera() {
        return this.valorCertificacionCartera;
    }

    public void setValorCertificacionCartera(BigDecimal valorCertificacionCartera) {
        this.valorCertificacionCartera = valorCertificacionCartera;
    }

    public String getJuzgadoInicial() {
        return this.juzgadoInicial;
    }

    public void setJuzgadoInicial(String juzgadoInicial) {
        this.juzgadoInicial = juzgadoInicial;
    }

    public String getJuzgadoActual() {
        return this.juzgadoActual;
    }

    public void setJuzgadoActual(String juzgadoActual) {
        this.juzgadoActual = juzgadoActual;
    }

    public String getNumeroProceso() {
        return this.numeroProceso;
    }

    public void setNumeroProceso(String numeroProceso) {
        this.numeroProceso = numeroProceso;
    }

    public String getEstadoRama() {
        return this.estadoRama;
    }

    public void setEstadoRama(String estadoRama) {
        this.estadoRama = estadoRama;
    }

    public String getNumeroEkogui() {
        return this.numeroEkogui;
    }

    public void setNumeroEkogui(String numeroEkogui) {
        this.numeroEkogui = numeroEkogui;
    }

    public LocalDate getFechaMandamientoAdmision() {
        return this.fechaMandamientoAdmision;
    }

    public void setFechaMandamientoAdmision(LocalDate fechaMandamientoAdmision) {
        this.fechaMandamientoAdmision = fechaMandamientoAdmision;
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

    public List<AvalistaDTO> getAvalistas() {
        return this.avalistas;
    }

    public void setAvalistas(List<AvalistaDTO> avalistas) {
        this.avalistas = avalistas;
    }

    public List<ContratoDTO> getContratos() {
        return this.contratos;
    }

    public void setContratos(List<ContratoDTO> contratos) {
        this.contratos = contratos;
    }

    public List<EtapaCasoDTO> getEtapasConCampos() {
        return this.etapasConCampos;
    }

    public void setEtapasConCampos(List<EtapaCasoDTO> etapasConCampos) {
        this.etapasConCampos = etapasConCampos;
    }

    public static class DocumentoDTO {
        private String idDocumento;
        private String idEtapaCaso;
        private String nombreArchivo;
        private String tipoArchivo;
        private String urlS3;
        private String operacion;
        private String archivoKey;

        public String getIdDocumento() {
            return this.idDocumento;
        }

        public void setIdDocumento(String idDocumento) {
            this.idDocumento = idDocumento;
        }

        public String getIdEtapaCaso() {
            return this.idEtapaCaso;
        }

        public void setIdEtapaCaso(String idEtapaCaso) {
            this.idEtapaCaso = idEtapaCaso;
        }

        public String getNombreArchivo() {
            return this.nombreArchivo;
        }

        public void setNombreArchivo(String nombreArchivo) {
            this.nombreArchivo = nombreArchivo;
        }

        public String getTipoArchivo() {
            return this.tipoArchivo;
        }

        public void setTipoArchivo(String tipoArchivo) {
            this.tipoArchivo = tipoArchivo;
        }

        public String getUrlS3() {
            return this.urlS3;
        }

        public void setUrlS3(String urlS3) {
            this.urlS3 = urlS3;
        }

        public String getOperacion() {
            return this.operacion;
        }

        public void setOperacion(String operacion) {
            this.operacion = operacion;
        }

        public String getArchivoKey() {
            return this.archivoKey;
        }

        public void setArchivoKey(String archivoKey) {
            this.archivoKey = archivoKey;
        }

        public boolean isNuevoDocumento() {
            return this.idDocumento == null || this.idDocumento.isEmpty();
        }

        public boolean tieneArchivoKey() {
            return this.archivoKey != null && !this.archivoKey.isEmpty();
        }
    }

    public static class CampoDTO {
        private String rolResponsable;
        private String idValor;
        @Size(max=1000, message="El valor no puede exceder 1000 caracteres")
        private @Size(max=1000, message="El valor no puede exceder 1000 caracteres") String valor;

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

    public static class EtapaCasoDTO {
        private String idEtapaCaso;
        private String observacion;
        @Valid
        private List<CampoDTO> campos;
        @Valid
        private List<DocumentoDTO> documentos;

        public String getIdEtapaCaso() {
            return this.idEtapaCaso;
        }

        public void setIdEtapaCaso(String idEtapaCaso) {
            this.idEtapaCaso = idEtapaCaso;
        }

        public String getObservacion() {
            return this.observacion;
        }

        public void setObservacion(String observacion) {
            this.observacion = observacion;
        }

        public List<CampoDTO> getCampos() {
            return this.campos;
        }

        public void setCampos(List<CampoDTO> campos) {
            this.campos = campos;
        }

        public List<DocumentoDTO> getDocumentos() {
            return this.documentos;
        }

        public void setDocumentos(List<DocumentoDTO> documentos) {
            this.documentos = documentos;
        }
    }

    public static class ContratoDTO {
        private String numContrato;
        private String claseContrato;

        public String getNumContrato() {
            return this.numContrato;
        }

        public void setNumContrato(String numContrato) {
            this.numContrato = numContrato;
        }

        public String getClaseContrato() {
            return this.claseContrato;
        }

        public void setClaseContrato(String claseContrato) {
            this.claseContrato = claseContrato;
        }
    }

    public static class AvalistaDTO {
        private String idAvalista;
        private String tipoIdentificacion;
        private String numIdentificacion;
        private String nombreCompleto;

        public String getIdAvalista() {
            return this.idAvalista;
        }

        public void setIdAvalista(String idAvalista) {
            this.idAvalista = idAvalista;
        }

        public String getTipoIdentificacion() {
            return this.tipoIdentificacion;
        }

        public void setTipoIdentificacion(String tipoIdentificacion) {
            this.tipoIdentificacion = tipoIdentificacion;
        }

        public String getNumIdentificacion() {
            return this.numIdentificacion;
        }

        public void setNumIdentificacion(String numIdentificacion) {
            this.numIdentificacion = numIdentificacion;
        }

        public String getNombreCompleto() {
            return this.nombreCompleto;
        }

        public void setNombreCompleto(String nombreCompleto) {
            this.nombreCompleto = nombreCompleto;
        }
    }
}

