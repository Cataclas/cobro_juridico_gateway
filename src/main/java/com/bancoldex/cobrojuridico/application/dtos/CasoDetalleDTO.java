package com.bancoldex.cobrojuridico.application.dtos;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * DTO para detalle completo de caso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
public class CasoDetalleDTO {

    private String idCaso;
    private String numCaso;
    private String descripcion;
    private LocalDate fechaInicio;
    private BigDecimal valorReclamado;
    private String estado;
    private String idAbogadoExterno;
    private String nombreAbogado;
    private List<ContraparteInfo> contrapartes;
    private List<AvalistaInfo> avalistas;
    private List<ContratoInfo> contratos;
    private FNGInfo fng;

    // Getters y Setters
    public String getIdCaso() { return idCaso; }
    public void setIdCaso(String idCaso) { this.idCaso = idCaso; }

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

    public String getNombreAbogado() { return nombreAbogado; }
    public void setNombreAbogado(String nombreAbogado) { this.nombreAbogado = nombreAbogado; }

    public List<ContraparteInfo> getContrapartes() { return contrapartes; }
    public void setContrapartes(List<ContraparteInfo> contrapartes) { this.contrapartes = contrapartes; }

    public List<AvalistaInfo> getAvalistas() { return avalistas; }
    public void setAvalistas(List<AvalistaInfo> avalistas) { this.avalistas = avalistas; }

    public List<ContratoInfo> getContratos() { return contratos; }
    public void setContratos(List<ContratoInfo> contratos) { this.contratos = contratos; }

    public FNGInfo getFng() { return fng; }
    public void setFng(FNGInfo fng) { this.fng = fng; }

    // Clases internas para información relacionada
    public static class ContraparteInfo {
        private String idContraparte;
        private String nombre;
        private String numeroDocumento;
        private String telefono;
        private String email;

        // Getters y Setters
        public String getIdContraparte() { return idContraparte; }
        public void setIdContraparte(String idContraparte) { this.idContraparte = idContraparte; }

        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }

        public String getNumeroDocumento() { return numeroDocumento; }
        public void setNumeroDocumento(String numeroDocumento) { this.numeroDocumento = numeroDocumento; }

        public String getTelefono() { return telefono; }
        public void setTelefono(String telefono) { this.telefono = telefono; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
    }

    public static class AvalistaInfo {
        private String idAvalista;
        private String nombre;
        private String numeroDocumento;
        private BigDecimal porcentajeAval;

        // Getters y Setters
        public String getIdAvalista() { return idAvalista; }
        public void setIdAvalista(String idAvalista) { this.idAvalista = idAvalista; }

        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }

        public String getNumeroDocumento() { return numeroDocumento; }
        public void setNumeroDocumento(String numeroDocumento) { this.numeroDocumento = numeroDocumento; }

        public BigDecimal getPorcentajeAval() { return porcentajeAval; }
        public void setPorcentajeAval(BigDecimal porcentajeAval) { this.porcentajeAval = porcentajeAval; }
    }

    public static class ContratoInfo {
        private String idContrato;
        private String numContrato;
        private String claseContrato;
        private String descripcion;

        // Getters y Setters
        public String getIdContrato() { return idContrato; }
        public void setIdContrato(String idContrato) { this.idContrato = idContrato; }

        public String getNumContrato() { return numContrato; }
        public void setNumContrato(String numContrato) { this.numContrato = numContrato; }

        public String getClaseContrato() { return claseContrato; }
        public void setClaseContrato(String claseContrato) { this.claseContrato = claseContrato; }

        public String getDescripcion() { return descripcion; }
        public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    }

    public static class FNGInfo {
        private String idFNG;
        private String numeroFNG;
        private String descripcion;
        private BigDecimal valorGarantia;

        // Getters y Setters
        public String getIdFNG() { return idFNG; }
        public void setIdFNG(String idFNG) { this.idFNG = idFNG; }

        public String getNumeroFNG() { return numeroFNG; }
        public void setNumeroFNG(String numeroFNG) { this.numeroFNG = numeroFNG; }

        public String getDescripcion() { return descripcion; }
        public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

        public BigDecimal getValorGarantia() { return valorGarantia; }
        public void setValorGarantia(BigDecimal valorGarantia) { this.valorGarantia = valorGarantia; }
    }
}