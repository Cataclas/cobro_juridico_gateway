package com.bancoldex.cobrojuridico.application.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LocationDto {
    
    @JsonProperty("id")
    private Long id;
    
    @JsonProperty("nombre")
    private String nombre;
    
    @JsonProperty("codigo")
    private String codigo;
    
    @JsonProperty("idPadre")
    private Long idPadre;

    public LocationDto() {}

    public LocationDto(Long id, String nombre, String codigo, Long idPadre) {
        this.id = id;
        this.nombre = nombre;
        this.codigo = codigo;
        this.idPadre = idPadre;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public Long getIdPadre() { return idPadre; }
    public void setIdPadre(Long idPadre) { this.idPadre = idPadre; }
}