package com.bancoldex.cobrojuridico.application.usecases;

import com.bancoldex.cobrojuridico.application.dtos.LocationDto;
import com.bancoldex.cobrojuridico.application.dtos.LocationInfoDto;
import com.bancoldex.cobrojuridico.infrastructure.clients.ParameterServiceClient;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LocationUseCase {

    private final ParameterServiceClient parameterClient;

    public LocationUseCase(ParameterServiceClient parameterClient) {
        this.parameterClient = parameterClient;
    }

    public List<LocationDto> getPaises() {
        return parameterClient.getPaises();
    }

    public List<LocationDto> getDepartamentos(Long idPais) {
        return parameterClient.getDepartamentos(idPais);
    }

    public List<LocationDto> getCiudades(Long idDepartamento) {
        return parameterClient.getCiudades(idDepartamento);
    }

    public LocationInfoDto getLocationInfo(Long idCiudad) {
        try {
            LocationDto ciudad = parameterClient.getCiudad(idCiudad);
            if (ciudad == null) return new LocationInfoDto("", "", "");

            List<LocationDto> departamentos = parameterClient.getDepartamentos(ciudad.getIdPadre());
            LocationDto departamento = departamentos.stream()
                .filter(d -> d.getId().equals(ciudad.getIdPadre()))
                .findFirst()
                .orElse(null);

            if (departamento == null) return new LocationInfoDto(ciudad.getNombre(), "", "");

            List<LocationDto> paises = parameterClient.getPaises();
            LocationDto pais = paises.stream()
                .filter(p -> p.getId().equals(departamento.getIdPadre()))
                .findFirst()
                .orElse(null);

            return new LocationInfoDto(
                ciudad.getNombre(),
                departamento != null ? departamento.getNombre() : "",
                pais != null ? pais.getNombre() : ""
            );
        } catch (Exception e) {
            return new LocationInfoDto("", "", "");
        }
    }
}