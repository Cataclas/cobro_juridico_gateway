package com.bancoldex.cobrojuridico.application.dtos;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * DTO para creación unificada de caso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
public class CreateCasoUnificadoDTO {

    // Datos del caso
    @NotBlank(message = "El número de caso es obligatorio")
    @Size(max = 50, message = "El número de caso no puede exceder 50 caracteres")
    private String numCaso;

    @Size(max = 500, message = "La descripción no puede exceder 500 caracteres")
    private String descripcion;

    private LocalDate fechaInicio;
    private BigDecimal valorReclamado;

    @Size(max = 50, message = "El estado no puede exceder 50 caracteres")
    private String estado;

    // Abogado externo
    @NotBlank(message = "El ID del abogado externo es obligatorio")
    @Size(max = 36, message = "El ID del abogado externo no puede exceder 36 caracteres")
    private String idAbogadoExterno;

    // Contrapartes
    @Valid
    private List<ContraparteDTO> contrapartes;

    // Avalistas
    @Valid
    private List<AvalistaDTO> avalistas;

    // Contratos
    @Valid
    private List<ContratoDTO> contratos;

    // FNG
    @Valid
    private FNGDTO fng;

    // Getters y Setters
    public String getNumCaso() { return numCaso; }
    public void setNumCaso(String numCaso) { this.numCaso = numCaso; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }

    public BigDecimal getValorReclamado() { return valorReclamado; }
    public void setValorReclamado(BigDecimal valorReclamado) { this.valorReclamado = valorReclamado; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getIdAbogadoExterno() { return idAbogadoExterno; }
    public void setIdAbogadoExterno(String idAbogadoExterno) { this.idAbogadoExterno = idAbogadoExterno; }

    public List<ContraparteDTO> getContrapartes() { return contrapartes; }
    public void setContrapartes(List<ContraparteDTO> contrapartes) { this.contrapartes = contrapartes; }

    public List<AvalistaDTO> getAvalistas() { return avalistas; }
    public void setAvalistas(List<AvalistaDTO> avalistas) { this.avalistas = avalistas; }

    public List<ContratoDTO> getContratos() { return contratos; }
    public void setContratos(List<ContratoDTO> contratos) { this.contratos = contratos; }

    public FNGDTO getFng() { return fng; }
    public void setFng(FNGDTO fng) { this.fng = fng; }

    // DTOs internos
    public static class ContraparteDTO {
        private String idContraparte; // ID existente opcional
        @NotBlank(message = "El nombre de la contraparte es obligatorio")
        private String nombre;
        private String tipoDocumento;
        private String numeroDocumento;
        private String telefono;
        private String email;
        private String direccion;

        public String getIdContraparte() { return idContraparte; }
        public void setIdContraparte(String idContraparte) { this.idContraparte = idContraparte; }

        // Getters y Setters
        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }

        public String getTipoDocumento() { return tipoDocumento; }
        public void setTipoDocumento(String tipoDocumento) { this.tipoDocumento = tipoDocumento; }

        public String getNumeroDocumento() { return numeroDocumento; }
        public void setNumeroDocumento(String numeroDocumento) { this.numeroDocumento = numeroDocumento; }

        public String getTelefono() { return telefono; }
        public void setTelefono(String telefono) { this.telefono = telefono; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        public String getDireccion() { return direccion; }
        public void setDireccion(String direccion) { this.direccion = direccion; }
    }

    public static class AvalistaDTO {
        private String idAvalista; // ID existente opcional
        @NotBlank(message = "El nombre del avalista es obligatorio")
        private String nombre;
        private String tipoDocumento;
        private String numeroDocumento;
        private BigDecimal porcentajeAval;

        public String getIdAvalista() { return idAvalista; }
        public void setIdAvalista(String idAvalista) { this.idAvalista = idAvalista; }

        // Getters y Setters
        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }

        public String getTipoDocumento() { return tipoDocumento; }
        public void setTipoDocumento(String tipoDocumento) { this.tipoDocumento = tipoDocumento; }

        public String getNumeroDocumento() { return numeroDocumento; }
        public void setNumeroDocumento(String numeroDocumento) { this.numeroDocumento = numeroDocumento; }

        public BigDecimal getPorcentajeAval() { return porcentajeAval; }
        public void setPorcentajeAval(BigDecimal porcentajeAval) { this.porcentajeAval = porcentajeAval; }
    }

    public static class ContratoDTO {
        private String idContrato; // ID existente opcional
        @NotBlank(message = "El número de contrato es obligatorio")
        private String numContrato;
        private String claseContrato;
        private String descripcion;

        public String getIdContrato() { return idContrato; }
        public void setIdContrato(String idContrato) { this.idContrato = idContrato; }

        // Getters y Setters
        public String getNumContrato() { return numContrato; }
        public void setNumContrato(String numContrato) { this.numContrato = numContrato; }

        public String getClaseContrato() { return claseContrato; }
        public void setClaseContrato(String claseContrato) { this.claseContrato = claseContrato; }

        public String getDescripcion() { return descripcion; }
        public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    }

    public static class FNGDTO {
        @NotBlank(message = "El número FNG es obligatorio")
        private String numeroFNG;
        private String descripcion;
        private BigDecimal valorGarantia;

        // Getters y Setters
        public String getNumeroFNG() { return numeroFNG; }
        public void setNumeroFNG(String numeroFNG) { this.numeroFNG = numeroFNG; }

        public String getDescripcion() { return descripcion; }
        public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

        public BigDecimal getValorGarantia() { return valorGarantia; }
        public void setValorGarantia(BigDecimal valorGarantia) { this.valorGarantia = valorGarantia; }
    }
}