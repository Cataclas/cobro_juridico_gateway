package com.bancoldex.cobrojuridico.application.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@JsonInclude(value = JsonInclude.Include.NON_NULL)
@Schema(description = "Caso enriquecido con datos relacionados")
public class CasoEnriquecidoDTO {
    @Schema(description = "ID único del caso")
    private String idCaso;
    
    @Schema(description = "Número consecutivo del caso")
    private Long numCaso;
    
    @Schema(description = "ID del tipo de proceso")
    private String idTipoProceso;
    
    @Schema(description = "Grupo del caso")
    private String grupo;
    
    @Schema(description = "Jurisdicción")
    private String jurisdiccion;
    
    @Schema(description = "Acción legal")
    private String accion;
    
    @Schema(description = "Descripción del activo")
    private String descripcionActivo;
    
    @Schema(description = "Fecha de radicación interna")
    private LocalDate fechaRadicacionInterna;
    
    @Schema(description = "Fecha de envío al abogado externo")
    private LocalDate fechaEnvioAbogadoExterno;
    
    @Schema(description = "Estado del caso")
    private String estado;
    
    @Schema(description = "Valor de pretensiones")
    private BigDecimal valorPretensiones;
    
    @Schema(description = "Valor de provisión")
    private BigDecimal valorProvision;
    
    @Schema(description = "Valor de contingencia")
    private BigDecimal valorContingencia;
    
    @Schema(description = "Indica si está castigado")
    private String castigado;
    
    @Schema(description = "Calificación de riesgo")
    private String calificacionRiesgo;
    
    @Schema(description = "Índice")
    private Integer indice;
    
    @Schema(description = "ID de ciudad")
    private String idCiudad;
    
    @Schema(description = "Información de ubicación")
    private LocationInfoDto ubicacion;
    
    @Schema(description = "Observaciones")
    private String observaciones;
    
    @Schema(description = "Datos de la contraparte")
    private ContraparteDTO contraparte;
    
    @Schema(description = "Datos del abogado externo")
    private AbogadoExternoDTO abogadoExterno;
    
    @Schema(description = "Lista de avalistas")
    private List<AvalistaDTO> avalistas;
    
    @Schema(description = "Lista de contratos")
    private List<ContratoDTO> contratos;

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

    public String getIdTipoProceso() {
        return this.idTipoProceso;
    }

    public void setIdTipoProceso(String idTipoProceso) {
        this.idTipoProceso = idTipoProceso;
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

    public String getAccion() {
        return this.accion;
    }

    public void setAccion(String accion) {
        this.accion = accion;
    }

    public String getDescripcionActivo() {
        return this.descripcionActivo;
    }

    public void setDescripcionActivo(String descripcionActivo) {
        this.descripcionActivo = descripcionActivo;
    }

    public LocalDate getFechaRadicacionInterna() {
        return this.fechaRadicacionInterna;
    }

    public void setFechaRadicacionInterna(LocalDate fechaRadicacionInterna) {
        this.fechaRadicacionInterna = fechaRadicacionInterna;
    }

    public LocalDate getFechaEnvioAbogadoExterno() {
        return this.fechaEnvioAbogadoExterno;
    }

    public void setFechaEnvioAbogadoExterno(LocalDate fechaEnvioAbogadoExterno) {
        this.fechaEnvioAbogadoExterno = fechaEnvioAbogadoExterno;
    }

    public String getEstado() {
        return this.estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public BigDecimal getValorPretensiones() {
        return this.valorPretensiones;
    }

    public void setValorPretensiones(BigDecimal valorPretensiones) {
        this.valorPretensiones = valorPretensiones;
    }

    public BigDecimal getValorProvision() {
        return this.valorProvision;
    }

    public void setValorProvision(BigDecimal valorProvision) {
        this.valorProvision = valorProvision;
    }

    public BigDecimal getValorContingencia() {
        return this.valorContingencia;
    }

    public void setValorContingencia(BigDecimal valorContingencia) {
        this.valorContingencia = valorContingencia;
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

    public Integer getIndice() {
        return this.indice;
    }

    public void setIndice(Integer indice) {
        this.indice = indice;
    }

    public String getIdCiudad() {
        return this.idCiudad;
    }

    public void setIdCiudad(String idCiudad) {
        this.idCiudad = idCiudad;
    }

    public LocationInfoDto getUbicacion() {
        return this.ubicacion;
    }

    public void setUbicacion(LocationInfoDto ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getObservaciones() {
        return this.observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public ContraparteDTO getContraparte() {
        return this.contraparte;
    }

    public void setContraparte(ContraparteDTO contraparte) {
        this.contraparte = contraparte;
    }

    public AbogadoExternoDTO getAbogadoExterno() {
        return this.abogadoExterno;
    }

    public void setAbogadoExterno(AbogadoExternoDTO abogadoExterno) {
        this.abogadoExterno = abogadoExterno;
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
}