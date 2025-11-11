package com.bancoldex.cobrojuridico.application.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;

@Schema(description = "Resumen de caso para listados")
public class CasoResumenDTO {
    @Schema(description = "ID del caso")
    private String idCaso;
    
    @Schema(description = "Número consecutivo del caso")
    private Long numCaso;
    
    @Schema(description = "Grupo del caso")
    private String grupo;
    
    @Schema(description = "Nombre de la acción legal")
    private String accion;
    
    @Schema(description = "Nombre/Razón social de la contraparte")
    private String contraparteNombre;
    
    @Schema(description = "Número de identificación de la contraparte")
    private String contraparteIdentificacion;
    
    @Schema(description = "Estado en inventario")
    private String estado;
    
    @Schema(description = "Nombre del abogado externo asignado")
    private String abogadoExterno;
    
    @Schema(description = "Fecha de envío al abogado externo")
    private LocalDate fechaEnvioAbogadoExterno;
    
    @Schema(description = "Indica si el caso es borrador")
    private String borrador;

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

    public String getAccion() {
        return this.accion;
    }

    public void setAccion(String accion) {
        this.accion = accion;
    }

    public String getContraparteNombre() {
        return this.contraparteNombre;
    }

    public void setContraparteNombre(String contraparteNombre) {
        this.contraparteNombre = contraparteNombre;
    }

    public String getContraparteIdentificacion() {
        return this.contraparteIdentificacion;
    }

    public void setContraparteIdentificacion(String contraparteIdentificacion) {
        this.contraparteIdentificacion = contraparteIdentificacion;
    }

    public String getEstado() {
        return this.estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getAbogadoExterno() {
        return this.abogadoExterno;
    }

    public void setAbogadoExterno(String abogadoExterno) {
        this.abogadoExterno = abogadoExterno;
    }

    public LocalDate getFechaEnvioAbogadoExterno() {
        return this.fechaEnvioAbogadoExterno;
    }

    public void setFechaEnvioAbogadoExterno(LocalDate fechaEnvioAbogadoExterno) {
        this.fechaEnvioAbogadoExterno = fechaEnvioAbogadoExterno;
    }

    public String getBorrador() {
        return borrador;
    }

    public void setBorrador(String borrador) {
        this.borrador = borrador;
    }
}