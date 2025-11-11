package com.bancoldex.cobrojuridico.application.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * DTO para abogado externo en respuesta enriquecida.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Datos de abogado externo")
public class AbogadoExternoEnriquecidoDTO {

    @Schema(description = "ID del abogado externo")
    private String idAbogadoExterno;

    @Schema(description = "Tipo de identificación")
    private String tipoIdentificacion;

    @Schema(description = "Número de identificación")
    private String numIdentificacion;

    @Schema(description = "Número de tarjeta profesional")
    private String numTarjetaProfesional;

    @Schema(description = "Género")
    private String genero;

    @Schema(description = "Teléfono")
    private String telefono;

    @Schema(description = "Dirección")
    private String direccion;

    // Constructores
    public AbogadoExternoEnriquecidoDTO() {}

    // Getters y Setters
    public String getIdAbogadoExterno() { return idAbogadoExterno; }
    public void setIdAbogadoExterno(String idAbogadoExterno) { this.idAbogadoExterno = idAbogadoExterno; }

    public String getTipoIdentificacion() { return tipoIdentificacion; }
    public void setTipoIdentificacion(String tipoIdentificacion) { this.tipoIdentificacion = tipoIdentificacion; }

    public String getNumIdentificacion() { return numIdentificacion; }
    public void setNumIdentificacion(String numIdentificacion) { this.numIdentificacion = numIdentificacion; }

    public String getNumTarjetaProfesional() { return numTarjetaProfesional; }
    public void setNumTarjetaProfesional(String numTarjetaProfesional) { this.numTarjetaProfesional = numTarjetaProfesional; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
}