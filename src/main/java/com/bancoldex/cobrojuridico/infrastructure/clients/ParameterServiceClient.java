package com.bancoldex.cobrojuridico.infrastructure.clients;

import com.bancoldex.cobrojuridico.application.dtos.LocationDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.RestClientException;

import java.util.List;
import java.util.Map;

@Component
public class ParameterServiceClient {

    private final RestTemplate restTemplate;
    private final String parameterServiceUrl;

    public ParameterServiceClient(RestTemplate restTemplate, 
                                @Value("${services.parameter.url:http://localhost:8084}") String parameterServiceUrl) {
        this.restTemplate = restTemplate;
        this.parameterServiceUrl = parameterServiceUrl;
    }

    @SuppressWarnings("unchecked")
    public List<LocationDto> getPaises() {
        try {
            Map<String, Object> response = restTemplate.getForObject(
                parameterServiceUrl + "/parametros/paises", Map.class);
            return (List<LocationDto>) response.get("data");
        } catch (RestClientException e) {
            throw new RuntimeException("Error al obtener países", e);
        }
    }

    @SuppressWarnings("unchecked")
    public List<LocationDto> getDepartamentos(Long idPais) {
        try {
            Map<String, Object> response = restTemplate.getForObject(
                parameterServiceUrl + "/parametros/departamentos/" + idPais, Map.class);
            return (List<LocationDto>) response.get("data");
        } catch (RestClientException e) {
            throw new RuntimeException("Error al obtener departamentos", e);
        }
    }

    @SuppressWarnings("unchecked")
    public List<LocationDto> getCiudades(Long idDepartamento) {
        try {
            Map<String, Object> response = restTemplate.getForObject(
                parameterServiceUrl + "/parametros/ciudades/" + idDepartamento, Map.class);
            return (List<LocationDto>) response.get("data");
        } catch (RestClientException e) {
            throw new RuntimeException("Error al obtener ciudades", e);
        }
    }

    @SuppressWarnings("unchecked")
    public LocationDto getCiudad(Long idCiudad) {
        try {
            Map<String, Object> response = restTemplate.getForObject(
                parameterServiceUrl + "/parametros/ciudades/ciudad/" + idCiudad, Map.class);
            return (LocationDto) response.get("data");
        } catch (RestClientException e) {
            throw new RuntimeException("Error al obtener ciudad", e);
        }
    }
}