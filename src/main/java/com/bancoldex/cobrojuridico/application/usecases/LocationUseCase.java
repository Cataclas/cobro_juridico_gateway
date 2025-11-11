/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Service
 */
package com.bancoldex.cobrojuridico.application.usecases;

import com.bancoldex.cobrojuridico.application.dtos.CiudadDTO;
import com.bancoldex.cobrojuridico.application.dtos.DepartamentoDTO;
import com.bancoldex.cobrojuridico.application.dtos.LocationInfoDto;
import com.bancoldex.cobrojuridico.application.dtos.PaisDto;
import com.bancoldex.cobrojuridico.infrastructure.clients.ParameterServiceClient;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class LocationUseCase {
    private final ParameterServiceClient parameterClient;

    public LocationUseCase(ParameterServiceClient parameterClient) {
        this.parameterClient = parameterClient;
    }

    public List<PaisDto> getPaises() {
        return this.parameterClient.getPaises();
    }

    public List<DepartamentoDTO> getDepartamentos(Long idPais) {
        return this.parameterClient.getDepartamentos(idPais);
    }

    public List<CiudadDTO> getCiudades(Long idDepartamento) {
        return this.parameterClient.getCiudades(idDepartamento);
    }

    public LocationInfoDto getLocationInfo(Long idCiudad) {
        try {
            CiudadDTO ciudad = this.parameterClient.getCiudad(idCiudad);
            if (ciudad == null) {
                return new LocationInfoDto("", "", "");
            }
            DepartamentoDTO departamento = this.parameterClient.getDepartamento(ciudad.getIdDepartamento());
            if (departamento == null) {
                return new LocationInfoDto(ciudad.getNombreCiudad(), "", "");
            }
            PaisDto pais = this.parameterClient.getPais(departamento.getIdPais());
            return new LocationInfoDto(ciudad.getNombreCiudad(), departamento.getNombreDepartamento(), pais != null ? pais.getNombrePais() : "");
        }
        catch (Exception e) {
            return new LocationInfoDto("", "", "");
        }
    }
}

