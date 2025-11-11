/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.stereotype.Component
 *  org.springframework.web.client.RestClientException
 *  org.springframework.web.client.RestTemplate
 */
package com.bancoldex.cobrojuridico.infrastructure.clients;

import com.bancoldex.cobrojuridico.application.dtos.CiudadDTO;
import com.bancoldex.cobrojuridico.application.dtos.DepartamentoDTO;
import com.bancoldex.cobrojuridico.application.dtos.PaisDto;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Component
public class ParameterServiceClient {
    private final RestTemplate restTemplate;
    private final String parameterServiceUrl;

    public ParameterServiceClient(RestTemplate restTemplate, @Value(value="${services.parameter.url:http://localhost:8084}") String parameterServiceUrl) {
        this.restTemplate = restTemplate;
        this.parameterServiceUrl = parameterServiceUrl;
    }

    public List<PaisDto> getPaises() {
        try {
            Map<String, Object> response = (Map<String, Object>)this.restTemplate.getForObject(this.parameterServiceUrl + "/parametros/paises", Map.class, new Object[0]);
            List<Map<String, Object>> data = (List<Map<String, Object>>)response.get("data");
            return data.stream().map(this::mapToPaisDto).toList();
        }
        catch (RestClientException e) {
            throw new RuntimeException("Error al obtener pa\u00edses", e);
        }
    }

    public List<DepartamentoDTO> getDepartamentos(Long idPais) {
        try {
            Map<String, Object> response = (Map<String, Object>)this.restTemplate.getForObject(this.parameterServiceUrl + "/parametros/departamentos/" + idPais, Map.class, new Object[0]);
            List<Map<String, Object>> data = (List<Map<String, Object>>)response.get("data");
            return data.stream().map(this::mapToDepartamentoDto).toList();
        }
        catch (RestClientException e) {
            throw new RuntimeException("Error al obtener departamentos", e);
        }
    }

    public List<CiudadDTO> getCiudades(Long idDepartamento) {
        try {
            Map<String, Object> response = (Map<String, Object>)this.restTemplate.getForObject(this.parameterServiceUrl + "/parametros/ciudades/" + idDepartamento, Map.class, new Object[0]);
            List<Map<String, Object>> data = (List<Map<String, Object>>)response.get("data");
            return data.stream().map(this::mapToCiudadDto).toList();
        }
        catch (RestClientException e) {
            throw new RuntimeException("Error al obtener ciudades", e);
        }
    }

    public CiudadDTO getCiudad(Long idCiudad) {
        try {
            Map<String, Object> response = (Map<String, Object>)this.restTemplate.getForObject(this.parameterServiceUrl + "/parametros/ciudades/ciudad/" + idCiudad, Map.class, new Object[0]);
            List<Map<String, Object>> data = (List<Map<String, Object>>)response.get("data");
            return data.isEmpty() ? null : this.mapToCiudadDto(data.get(0));
        }
        catch (RestClientException e) {
            throw new RuntimeException("Error al obtener ciudad", e);
        }
    }

    public DepartamentoDTO getDepartamento(Long idDepartamento) {
        try {
            Map<String, Object> response = (Map<String, Object>)this.restTemplate.getForObject(this.parameterServiceUrl + "/parametros/departamentos/departamento/" + idDepartamento, Map.class, new Object[0]);
            List<Map<String, Object>> data = (List<Map<String, Object>>)response.get("data");
            return data.isEmpty() ? null : this.mapToDepartamentoDto(data.get(0));
        }
        catch (RestClientException e) {
            throw new RuntimeException("Error al obtener departamento", e);
        }
    }

    public PaisDto getPais(Long idPais) {
        try {
            Map<String, Object> response = (Map<String, Object>)this.restTemplate.getForObject(this.parameterServiceUrl + "/parametros/paises/" + idPais, Map.class, new Object[0]);
            List<Map<String, Object>> data = (List<Map<String, Object>>)response.get("data");
            return data.isEmpty() ? null : this.mapToPaisDto(data.get(0));
        }
        catch (RestClientException e) {
            throw new RuntimeException("Error al obtener pa\u00eds", e);
        }
    }

    private PaisDto mapToPaisDto(Map<String, Object> data) {
        if (data == null) {
            return null;
        }
        String nombre = (String)data.get("nombrePais");
        return new PaisDto(data.get("idPais") != null ? Long.valueOf(((Number)data.get("idPais")).longValue()) : null, nombre != null ? nombre.trim() : null);
    }

    private DepartamentoDTO mapToDepartamentoDto(Map<String, Object> data) {
        if (data == null) {
            return null;
        }
        String nombre = (String)data.get("nombreDepartamento");
        return new DepartamentoDTO(data.get("idDepartamento") != null ? Long.valueOf(((Number)data.get("idDepartamento")).longValue()) : null, nombre != null ? nombre.trim() : null, data.get("idPais") != null ? Long.valueOf(((Number)data.get("idPais")).longValue()) : null);
    }

    private CiudadDTO mapToCiudadDto(Map<String, Object> data) {
        if (data == null) {
            return null;
        }
        String nombre = (String)data.get("nombreCiudad");
        return new CiudadDTO(data.get("idCiudad") != null ? Long.valueOf(((Number)data.get("idCiudad")).longValue()) : null, nombre != null ? nombre.trim() : null, data.get("idDepartamento") != null ? Long.valueOf(((Number)data.get("idDepartamento")).longValue()) : null);
    }
}

