package com.bancoldex.cobrojuridico.application.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * DTO para contraparte en respuesta enriquecida.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Datos de contraparte")
public class ContraparteEnriquecidaDTO {

    @Schema(description = "ID de la contraparte")
    private String idContraparte;

    @Schema(description = "Tipo de identificación")
    private String tipoIdentificacion;

    @Schema(description = "Número de identificación")
    private String numIdentificacion;

    @Schema(description = "Razón social")
    private String razonSocial;

    @Schema(description = "Nombre completo")
    private String nombreCompleto;

    // Constructores
    public ContraparteEnriquecidaDTO() {}

    // Getters y Setters
    public String getIdContraparte() { return idContraparte; }
    public void setIdContraparte(String idContraparte) { this.idContraparte = idContraparte; }

    public String getTipoIdentificacion() { return tipoIdentificacion; }
    public void setTipoIdentificacion(String tipoIdentificacion) { this.tipoIdentificacion = tipoIdentificacion; }

    public String getNumIdentificacion() { return numIdentificacion; }
    public void setNumIdentificacion(String numIdentificacion) { this.numIdentificacion = numIdentificacion; }

    public String getRazonSocial() { return razonSocial; }
    public void setRazonSocial(String razonSocial) { this.razonSocial = razonSocial; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }
}