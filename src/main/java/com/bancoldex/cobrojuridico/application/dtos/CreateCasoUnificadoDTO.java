package com.bancoldex.cobrojuridico.application.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Schema(description = "DTO para creación unificada de caso")
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreateCasoUnificadoDTO {
    @NotBlank(message = "El ID del tipo proceso es obligatorio")
    @Size(max = 36, message = "El ID del tipo proceso no puede exceder 36 caracteres")
    private String idTipoProceso;
    
    @Size(max = 100, message = "El grupo no puede exceder 100 caracteres")
    private String grupo;
    
    @Size(max = 100, message = "La jurisdicción no puede exceder 100 caracteres")
    private String jurisdiccion;
    
    @NotBlank(message = "El ID de la acción es obligatorio")
    @Size(max = 36, message = "El ID de la acción no puede exceder 36 caracteres")
    private String idAccion;
    
    @Size(max = 1000, message = "La descripción del activo no puede exceder 1000 caracteres")
    private String descripcionActivo;
    
    @Size(max = 36, message = "El ID del abogado externo no puede exceder 36 caracteres")
    private String idAbogadoExterno;
    
    @Schema(description = "Fecha de radicación interna", example = "2024-01-15")
    private LocalDate fecRadicacionInterna;
    
    @Schema(description = "Fecha de envío al abogado externo", example = "2024-01-20")
    private LocalDate fecEnvioAbogadoExterno;
    
    private BigDecimal valPretensiones;
    private BigDecimal valProvision;
    private BigDecimal valContingencia;
    
    @Size(max = 1, message = "Castigado debe ser S o N")
    private String castigado;
    
    @Size(max = 50, message = "La calificación de riesgo no puede exceder 50 caracteres")
    private String calificacionRiesgo;
    
    private BigDecimal indice;
    
    @Size(max = 36, message = "El ID de la ciudad no puede exceder 36 caracteres")
    private String idCiudad;
    
    @Size(max = 2000, message = "Las observaciones no pueden exceder 2000 caracteres")
    private String observaciones;
    
    @Schema(description = "Estado de inventario", example = "ACTIVO")
    @Size(max = 100, message = "El estado de inventario no puede exceder 100 caracteres")
    private String estadoInventario;
    
    @Schema(description = "Fecha del estado del proceso", example = "2024-01-15")
    private LocalDate fechaEstadoProceso;
    
    @Schema(description = "Fecha de admisión concursal", example = "2024-01-15")
    private LocalDate fechaAdmisionConcursal;
    
    @Schema(description = "Entidad encargada", example = "Superintendencia")
    @Size(max = 200, message = "La entidad encargada no puede exceder 200 caracteres")
    private String entidadEncargada;
    
    @Schema(description = "Número de expediente", example = "EXP-2024-001")
    @Size(max = 100, message = "El número de expediente no puede exceder 100 caracteres")
    private String numeroExpediente;
    
    @Schema(description = "Valor certificación cartera", example = "45000000")
    private BigDecimal valorCertificacionCartera;
    
    @Schema(description = "Juzgado inicial", example = "Juzgado Civil del Circuito")
    @Size(max = 200, message = "El juzgado inicial no puede exceder 200 caracteres")
    private String juzgadoInicial;
    
    @Schema(description = "Juzgado actual", example = "Juzgado Civil del Circuito")
    @Size(max = 200, message = "El juzgado actual no puede exceder 200 caracteres")
    private String juzgadoActual;
    
    @Schema(description = "Número de proceso", example = "PROC-2024-001")
    @Size(max = 100, message = "El número de proceso no puede exceder 100 caracteres")
    private String numeroProceso;
    
    @Schema(description = "Estado rama", example = "EN_TRAMITE")
    @Size(max = 100, message = "El estado rama no puede exceder 100 caracteres")
    private String estadoRama;
    
    @Schema(description = "Número EKOGUI", example = "EKO-2024-001")
    @Size(max = 100, message = "El número EKOGUI no puede exceder 100 caracteres")
    private String numeroEkogui;
    
    @Schema(description = "Fecha del mandamiento de admisión", example = "2024-03-01")
    private LocalDate fechaMandamientoAdmision;
    
    @Schema(description = "Fecha de presentación de demanda", example = "2024-03-15")
    private LocalDate fechaPresentacionDemanda;
    
    @Schema(description = "Abogado interno", example = "Juan Pérez")
    @Size(max = 100, message = "El abogado interno no puede exceder 100 caracteres")
    private String abogadoInterno;
    
    @Schema(description = "Borrador", example = "S")
    @Size(max = 1, message = "Borrador debe ser S o N")
    private String borrador;
    
    @Valid
    private List<ContraparteDTO> contrapartes;
    
    @Valid
    private List<AvalistaDTO> avalistas;
    
    @Valid
    private List<ContratoDTO> contratos;

    // Getters and Setters
    public String getIdTipoProceso() { return idTipoProceso; }
    public void setIdTipoProceso(String idTipoProceso) { this.idTipoProceso = idTipoProceso; }
    
    public String getGrupo() { return grupo; }
    public void setGrupo(String grupo) { this.grupo = grupo; }
    
    public String getJurisdiccion() { return jurisdiccion; }
    public void setJurisdiccion(String jurisdiccion) { this.jurisdiccion = jurisdiccion; }
    
    public String getIdAccion() { return idAccion; }
    public void setIdAccion(String idAccion) { this.idAccion = idAccion; }
    
    public String getDescripcionActivo() { return descripcionActivo; }
    public void setDescripcionActivo(String descripcionActivo) { this.descripcionActivo = descripcionActivo; }
    
    public String getIdAbogadoExterno() { return idAbogadoExterno; }
    public void setIdAbogadoExterno(String idAbogadoExterno) { this.idAbogadoExterno = idAbogadoExterno; }
    
    public LocalDate getFecRadicacionInterna() { return fecRadicacionInterna; }
    public void setFecRadicacionInterna(LocalDate fecRadicacionInterna) { this.fecRadicacionInterna = fecRadicacionInterna; }
    
    public LocalDate getFecEnvioAbogadoExterno() { return fecEnvioAbogadoExterno; }
    public void setFecEnvioAbogadoExterno(LocalDate fecEnvioAbogadoExterno) { this.fecEnvioAbogadoExterno = fecEnvioAbogadoExterno; }
    
    public BigDecimal getValPretensiones() { return valPretensiones; }
    public void setValPretensiones(BigDecimal valPretensiones) { this.valPretensiones = valPretensiones; }
    
    public BigDecimal getValProvision() { return valProvision; }
    public void setValProvision(BigDecimal valProvision) { this.valProvision = valProvision; }
    
    public BigDecimal getValContingencia() { return valContingencia; }
    public void setValContingencia(BigDecimal valContingencia) { this.valContingencia = valContingencia; }
    
    public String getCastigado() { return castigado; }
    public void setCastigado(String castigado) { this.castigado = castigado; }
    
    public String getCalificacionRiesgo() { return calificacionRiesgo; }
    public void setCalificacionRiesgo(String calificacionRiesgo) { this.calificacionRiesgo = calificacionRiesgo; }
    
    public BigDecimal getIndice() { return indice; }
    public void setIndice(BigDecimal indice) { this.indice = indice; }
    
    public String getIdCiudad() { return idCiudad; }
    public void setIdCiudad(String idCiudad) { this.idCiudad = idCiudad; }
    
    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
    
    public String getEstadoInventario() { return estadoInventario; }
    public void setEstadoInventario(String estadoInventario) { this.estadoInventario = estadoInventario; }
    
    public LocalDate getFechaEstadoProceso() { return fechaEstadoProceso; }
    public void setFechaEstadoProceso(LocalDate fechaEstadoProceso) { this.fechaEstadoProceso = fechaEstadoProceso; }
    
    public LocalDate getFechaAdmisionConcursal() { return fechaAdmisionConcursal; }
    public void setFechaAdmisionConcursal(LocalDate fechaAdmisionConcursal) { this.fechaAdmisionConcursal = fechaAdmisionConcursal; }
    
    public String getEntidadEncargada() { return entidadEncargada; }
    public void setEntidadEncargada(String entidadEncargada) { this.entidadEncargada = entidadEncargada; }
    
    public String getNumeroExpediente() { return numeroExpediente; }
    public void setNumeroExpediente(String numeroExpediente) { this.numeroExpediente = numeroExpediente; }
    
    public BigDecimal getValorCertificacionCartera() { return valorCertificacionCartera; }
    public void setValorCertificacionCartera(BigDecimal valorCertificacionCartera) { this.valorCertificacionCartera = valorCertificacionCartera; }
    
    public String getJuzgadoInicial() { return juzgadoInicial; }
    public void setJuzgadoInicial(String juzgadoInicial) { this.juzgadoInicial = juzgadoInicial; }
    
    public String getJuzgadoActual() { return juzgadoActual; }
    public void setJuzgadoActual(String juzgadoActual) { this.juzgadoActual = juzgadoActual; }
    
    public String getNumeroProceso() { return numeroProceso; }
    public void setNumeroProceso(String numeroProceso) { this.numeroProceso = numeroProceso; }
    
    public String getEstadoRama() { return estadoRama; }
    public void setEstadoRama(String estadoRama) { this.estadoRama = estadoRama; }
    
    public String getNumeroEkogui() { return numeroEkogui; }
    public void setNumeroEkogui(String numeroEkogui) { this.numeroEkogui = numeroEkogui; }
    
    public LocalDate getFechaMandamientoAdmision() { return fechaMandamientoAdmision; }
    public void setFechaMandamientoAdmision(LocalDate fechaMandamientoAdmision) { this.fechaMandamientoAdmision = fechaMandamientoAdmision; }
    
    public LocalDate getFechaPresentacionDemanda() { return fechaPresentacionDemanda; }
    public void setFechaPresentacionDemanda(LocalDate fechaPresentacionDemanda) { this.fechaPresentacionDemanda = fechaPresentacionDemanda; }
    
    public String getAbogadoInterno() { return abogadoInterno; }
    public void setAbogadoInterno(String abogadoInterno) { this.abogadoInterno = abogadoInterno; }
    
    public String getBorrador() { return borrador; }
    public void setBorrador(String borrador) { this.borrador = borrador; }
    
    public List<ContraparteDTO> getContrapartes() { return contrapartes; }
    public void setContrapartes(List<ContraparteDTO> contrapartes) { this.contrapartes = contrapartes; }
    
    public List<AvalistaDTO> getAvalistas() { return avalistas; }
    public void setAvalistas(List<AvalistaDTO> avalistas) { this.avalistas = avalistas; }
    
    public List<ContratoDTO> getContratos() { return contratos; }
    public void setContratos(List<ContratoDTO> contratos) { this.contratos = contratos; }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ContraparteDTO {
        private String idContraparte;
        
        @NotBlank(message = "El tipo de identificación es obligatorio")
        private String tipoIdentificacion;
        
        @NotBlank(message = "El número de identificación es obligatorio")
        private String numIdentificacion;
        
        private String nombreCompleto;
        private String razonSocial;

        public String getIdContraparte() { return idContraparte; }
        public void setIdContraparte(String idContraparte) { this.idContraparte = idContraparte; }
        
        public String getTipoIdentificacion() { return tipoIdentificacion; }
        public void setTipoIdentificacion(String tipoIdentificacion) { this.tipoIdentificacion = tipoIdentificacion; }
        
        public String getNumIdentificacion() { return numIdentificacion; }
        public void setNumIdentificacion(String numIdentificacion) { this.numIdentificacion = numIdentificacion; }
        
        public String getNombreCompleto() { return nombreCompleto; }
        public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }
        
        public String getRazonSocial() { return razonSocial; }
        public void setRazonSocial(String razonSocial) { this.razonSocial = razonSocial; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class AvalistaDTO {
        private String idAvalista;
        
        @NotBlank(message = "El tipo de identificación es obligatorio")
        private String tipoIdentificacion;
        
        @NotBlank(message = "El número de identificación es obligatorio")
        private String numIdentificacion;
        
        private String nombreCompleto;

        public String getIdAvalista() { return idAvalista; }
        public void setIdAvalista(String idAvalista) { this.idAvalista = idAvalista; }
        
        public String getTipoIdentificacion() { return tipoIdentificacion; }
        public void setTipoIdentificacion(String tipoIdentificacion) { this.tipoIdentificacion = tipoIdentificacion; }
        
        public String getNumIdentificacion() { return numIdentificacion; }
        public void setNumIdentificacion(String numIdentificacion) { this.numIdentificacion = numIdentificacion; }
        
        public String getNombreCompleto() { return nombreCompleto; }
        public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ContratoDTO {
        private String idContrato;
        
        @NotBlank(message = "La clase de contrato es obligatoria")
        private String claseContrato;
        
        @NotBlank(message = "El número de contrato es obligatorio")
        private String numContrato;

        public String getIdContrato() { return idContrato; }
        public void setIdContrato(String idContrato) { this.idContrato = idContrato; }
        
        public String getClaseContrato() { return claseContrato; }
        public void setClaseContrato(String claseContrato) { this.claseContrato = claseContrato; }
        
        public String getNumContrato() { return numContrato; }
        public void setNumContrato(String numContrato) { this.numContrato = numContrato; }
    }
}