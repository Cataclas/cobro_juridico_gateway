package com.bancoldex.cobrojuridico.application.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Schema(description = "Caso completo con todas las entidades relacionadas")
public class CasoCompletoDTO {
    @Schema(description = "ID único del caso")
    private String idCaso;
    
    @Schema(description = "Número consecutivo del caso")
    private Long numCaso;
    
    @Schema(description = "Grupo del caso")
    private String grupo;
    
    @Schema(description = "Jurisdicción")
    private String jurisdiccion;
    
    @Schema(description = "Descripción del activo")
    private String descripcionActivo;
    
    @Schema(description = "Fecha de radicación interna")
    private LocalDate fecRadicacionInterna;
    
    @Schema(description = "Fecha de envío al abogado externo")
    private LocalDate fecEnvioAbogadoExterno;
    
    @Schema(description = "Valor de pretensiones")
    private BigDecimal valPretensiones;
    
    @Schema(description = "Valor de provisión")
    private BigDecimal valProvision;
    
    @Schema(description = "Valor de contingencia")
    private BigDecimal valContingencia;
    
    @Schema(description = "Indica si está castigado")
    private String castigado;
    
    @Schema(description = "Calificación de riesgo")
    private String calificacionRiesgo;
    
    @Schema(description = "Índice")
    private BigDecimal indice;
    
    @Schema(description = "Observaciones")
    private String observaciones;
    
    @Schema(description = "Estado en inventario")
    private String estadoInventario;
    
    @Schema(description = "Fecha del estado del proceso")
    private LocalDate fechaEstadoProceso;
    
    @Schema(description = "Fecha de admisión concursal")
    private LocalDate fechaAdmisionConcursal;
    
    @Schema(description = "Entidad encargada")
    private String entidadEncargada;
    
    @Schema(description = "Número de expediente")
    private String numeroExpediente;
    
    @Schema(description = "Valor de certificación de cartera")
    private BigDecimal valorCertificacionCartera;
    
    @Schema(description = "Juzgado inicial")
    private String juzgadoInicial;
    
    @Schema(description = "Juzgado actual")
    private String juzgadoActual;
    
    @Schema(description = "Número de proceso")
    private String numeroProceso;
    
    @Schema(description = "Estado rama")
    private String estadoRama;
    
    @Schema(description = "Número EKOGUI")
    private String numeroEkogui;
    
    @Schema(description = "Fecha del mandamiento de admisión")
    private LocalDate fechaMandamientoAdmision;
    
    @Schema(description = "Fecha de presentación de demanda")
    private LocalDate fechaPresentacionDemanda;
    
    @Schema(description = "Abogado interno")
    private String abogadoInterno;
    
    @Schema(description = "Indica si es borrador")
    private String borrador;
    
    // Objetos relacionados embebidos
    @Schema(description = "Datos del abogado externo")
    private AbogadoExternoDTO abogadoExterno;
    
    @Schema(description = "Datos de la contraparte principal")
    private ContraparteDTO contraparte;
    
    @Schema(description = "Lista de avalistas")
    private List<AvalistaDTO> avalistas;
    
    @Schema(description = "Lista de contratos")
    private List<ContratoDTO> contratos;
    
    @Schema(description = "Datos de la acción legal")
    private AccionLegalDTO accionLegal;
    
    @Schema(description = "Datos del tipo de proceso")
    private TipoProcesoDTO tipoProceso;
    
    @Schema(description = "Etapas con campos y valores")
    private List<EtapaConCamposDTO> etapasConCampos;

    // Getters y Setters
    public String getIdCaso() {
        return this.idCaso;
    }

    public void setIdCaso(String idCaso) {
        this.idCaso = idCaso;
    }

    public Long getNumCaso() {
        return this.numCaso;
    }

    public void setNumCaso(Long numCaso) {
        this.numCaso = numCaso;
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

    public AbogadoExternoDTO getAbogadoExterno() {
        return this.abogadoExterno;
    }

    public void setAbogadoExterno(AbogadoExternoDTO abogadoExterno) {
        this.abogadoExterno = abogadoExterno;
    }

    public ContraparteDTO getContraparte() {
        return this.contraparte;
    }

    public void setContraparte(ContraparteDTO contraparte) {
        this.contraparte = contraparte;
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

    public AccionLegalDTO getAccionLegal() {
        return this.accionLegal;
    }

    public void setAccionLegal(AccionLegalDTO accionLegal) {
        this.accionLegal = accionLegal;
    }

    public TipoProcesoDTO getTipoProceso() {
        return this.tipoProceso;
    }

    public void setTipoProceso(TipoProcesoDTO tipoProceso) {
        this.tipoProceso = tipoProceso;
    }

    public List<EtapaConCamposDTO> getEtapasConCampos() {
        return this.etapasConCampos;
    }

    public void setEtapasConCampos(List<EtapaConCamposDTO> etapasConCampos) {
        this.etapasConCampos = etapasConCampos;
    }
}