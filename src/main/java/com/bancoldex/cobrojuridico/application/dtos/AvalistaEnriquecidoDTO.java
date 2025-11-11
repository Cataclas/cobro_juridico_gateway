package com.bancoldex.cobrojuridico.application.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

/**
 * DTO para avalista en respuesta enriquecida.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Datos de avalista con porcentaje")
public class AvalistaEnriquecidoDTO {

    @Schema(description = "ID del avalista")
    private String idAvalista;

    @Schema(description = "Tipo de identificación")
    private String tipoIdentificacion;

    @Schema(description = "Número de identificación")
    private String numIdentificacion;

    @Schema(description = "Razón social")
    private String razonSocial;

    @Schema(description = "Nombre completo")
    private String nombreCompleto;

    @Schema(description = "Porcentaje de aval")
    private BigDecimal porcentajeAval;

    // Constructores
    public AvalistaEnriquecidoDTO() {}

    // Getters y Setters
    public String getIdAvalista() { return idAvalista; }
    public void setIdAvalista(String idAvalista) { this.idAvalista = idAvalista; }

    public String getTipoIdentificacion() { return tipoIdentificacion; }
    public void setTipoIdentificacion(String tipoIdentificacion) { this.tipoIdentificacion = tipoIdentificacion; }

    public String getNumIdentificacion() { return numIdentificacion; }
    public void setNumIdentificacion(String numIdentificacion) { this.numIdentificacion = numIdentificacion; }

    public String getRazonSocial() { return razonSocial; }
    public void setRazonSocial(String razonSocial) { this.razonSocial = razonSocial; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public BigDecimal getPorcentajeAval() { return porcentajeAval; }
    public void setPorcentajeAval(BigDecimal porcentajeAval) { this.porcentajeAval = porcentajeAval; }
}