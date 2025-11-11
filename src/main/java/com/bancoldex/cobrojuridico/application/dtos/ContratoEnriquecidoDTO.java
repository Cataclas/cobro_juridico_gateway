package com.bancoldex.cobrojuridico.application.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;

/**
 * DTO para contrato en respuesta enriquecida.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Datos de contrato")
public class ContratoEnriquecidoDTO {

    @Schema(description = "ID del contrato")
    private String idContrato;

    @Schema(description = "Número de contrato")
    private String numContrato;

    @Schema(description = "Clase de contrato")
    private String claseContrato;

    @Schema(description = "Descripción")
    private String descripcion;

    @Schema(description = "Fecha de creación")
    private LocalDate fechaCreacion;

    // Constructores
    public ContratoEnriquecidoDTO() {}

    // Getters y Setters
    public String getIdContrato() { return idContrato; }
    public void setIdContrato(String idContrato) { this.idContrato = idContrato; }

    public String getNumContrato() { return numContrato; }
    public void setNumContrato(String numContrato) { this.numContrato = numContrato; }

    public String getClaseContrato() { return claseContrato; }
    public void setClaseContrato(String claseContrato) { this.claseContrato = claseContrato; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public LocalDate getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDate fechaCreacion) { this.fechaCreacion = fechaCreacion; }
}