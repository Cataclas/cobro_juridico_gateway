/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonInclude
 *  com.fasterxml.jackson.annotation.JsonInclude$Include
 *  io.swagger.v3.oas.annotations.media.Schema
 */
package com.bancoldex.cobrojuridico.application.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

@JsonInclude(value=JsonInclude.Include.NON_NULL)
@Schema(description="Datos de abogado externo")
public class AbogadoExternoDTO {
    private String idAbogadoExterno;
    private String tipoIdentificacion;
    private String numIdentificacion;
    private String numTarjetaProfesional;
    private String telefono;
    private String direccion;
    private String nombres;
    private String apellidos;
    private String email;
    private String ciudad;
    private String empresaAsesora;
    private String genero;

    public String getIdAbogadoExterno() {
        return this.idAbogadoExterno;
    }

    public void setIdAbogadoExterno(String idAbogadoExterno) {
        this.idAbogadoExterno = idAbogadoExterno;
    }

    public String getTipoIdentificacion() {
        return this.tipoIdentificacion;
    }

    public void setTipoIdentificacion(String tipoIdentificacion) {
        this.tipoIdentificacion = tipoIdentificacion;
    }

    public String getNumIdentificacion() {
        return this.numIdentificacion;
    }

    public void setNumIdentificacion(String numIdentificacion) {
        this.numIdentificacion = numIdentificacion;
    }

    public String getNumTarjetaProfesional() {
        return this.numTarjetaProfesional;
    }

    public void setNumTarjetaProfesional(String numTarjetaProfesional) {
        this.numTarjetaProfesional = numTarjetaProfesional;
    }

    public String getTelefono() {
        return this.telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return this.direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNombres() {
        return this.nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return this.apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCiudad() {
        return this.ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getEmpresaAsesora() {
        return this.empresaAsesora;
    }

    public void setEmpresaAsesora(String empresaAsesora) {
        this.empresaAsesora = empresaAsesora;
    }

    public String getGenero() {
        return this.genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }
}

