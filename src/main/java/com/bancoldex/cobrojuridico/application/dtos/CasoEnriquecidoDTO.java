package com.bancoldex.cobrojuridico.application.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * DTO para caso enriquecido con datos relacionados.
 * Sin campos redundantes de IDs.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Caso enriquecido con datos relacionados")
public class CasoEnriquecidoDTO {

    @Schema(description = "ID único del caso")
    private String idCaso;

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

    // Objetos embebidos (sin IDs redundantes)
    @Schema(description = "Datos de la contraparte")
    private ContraparteEnriquecidaDTO contraparte;

    @Schema(description = "Datos del abogado externo")
    private AbogadoExternoEnriquecidoDTO abogadoExterno;

    @Schema(description = "Lista de avalistas")
    private List<AvalistaEnriquecidoDTO> avalistas;

    @Schema(description = "Lista de contratos")
    private List<ContratoEnriquecidoDTO> contratos;

    @Schema(description = "Datos del FNG")
    private FNGEnriquecidoDTO fng;

    // Constructores
    public CasoEnriquecidoDTO() {}

    // Getters y Setters
    public String getIdCaso() { return idCaso; }
    public void setIdCaso(String idCaso) { this.idCaso = idCaso; }

    public String getIdTipoProceso() { return idTipoProceso; }
    public void setIdTipoProceso(String idTipoProceso) { this.idTipoProceso = idTipoProceso; }

    public String getGrupo() { return grupo; }
    public void setGrupo(String grupo) { this.grupo = grupo; }

    public String getJurisdiccion() { return jurisdiccion; }
    public void setJurisdiccion(String jurisdiccion) { this.jurisdiccion = jurisdiccion; }

    public String getAccion() { return accion; }
    public void setAccion(String accion) { this.accion = accion; }

    public String getDescripcionActivo() { return descripcionActivo; }
    public void setDescripcionActivo(String descripcionActivo) { this.descripcionActivo = descripcionActivo; }

    public LocalDate getFechaRadicacionInterna() { return fechaRadicacionInterna; }
    public void setFechaRadicacionInterna(LocalDate fechaRadicacionInterna) { this.fechaRadicacionInterna = fechaRadicacionInterna; }

    public LocalDate getFechaEnvioAbogadoExterno() { return fechaEnvioAbogadoExterno; }
    public void setFechaEnvioAbogadoExterno(LocalDate fechaEnvioAbogadoExterno) { this.fechaEnvioAbogadoExterno = fechaEnvioAbogadoExterno; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public BigDecimal getValorPretensiones() { return valorPretensiones; }
    public void setValorPretensiones(BigDecimal valorPretensiones) { this.valorPretensiones = valorPretensiones; }

    public BigDecimal getValorProvision() { return valorProvision; }
    public void setValorProvision(BigDecimal valorProvision) { this.valorProvision = valorProvision; }

    public BigDecimal getValorContingencia() { return valorContingencia; }
    public void setValorContingencia(BigDecimal valorContingencia) { this.valorContingencia = valorContingencia; }

    public String getCastigado() { return castigado; }
    public void setCastigado(String castigado) { this.castigado = castigado; }

    public String getCalificacionRiesgo() { return calificacionRiesgo; }
    public void setCalificacionRiesgo(String calificacionRiesgo) { this.calificacionRiesgo = calificacionRiesgo; }

    public Integer getIndice() { return indice; }
    public void setIndice(Integer indice) { this.indice = indice; }

    public String getIdCiudad() { return idCiudad; }
    public void setIdCiudad(String idCiudad) { this.idCiudad = idCiudad; }

    public LocationInfoDto getUbicacion() { return ubicacion; }
    public void setUbicacion(LocationInfoDto ubicacion) { this.ubicacion = ubicacion; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public ContraparteEnriquecidaDTO getContraparte() { return contraparte; }
    public void setContraparte(ContraparteEnriquecidaDTO contraparte) { this.contraparte = contraparte; }

    public AbogadoExternoEnriquecidoDTO getAbogadoExterno() { return abogadoExterno; }
    public void setAbogadoExterno(AbogadoExternoEnriquecidoDTO abogadoExterno) { this.abogadoExterno = abogadoExterno; }

    public List<AvalistaEnriquecidoDTO> getAvalistas() { return avalistas; }
    public void setAvalistas(List<AvalistaEnriquecidoDTO> avalistas) { this.avalistas = avalistas; }

    public List<ContratoEnriquecidoDTO> getContratos() { return contratos; }
    public void setContratos(List<ContratoEnriquecidoDTO> contratos) { this.contratos = contratos; }

    public FNGEnriquecidoDTO getFng() { return fng; }
    public void setFng(FNGEnriquecidoDTO fng) { this.fng = fng; }
}