/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Service
 *  org.springframework.transaction.annotation.Transactional
 */
package com.bancoldex.cobrojuridico.application.usecases;

import com.bancoldex.cobrojuridico.application.dtos.CasoCompletoDTO;
import com.bancoldex.cobrojuridico.application.ports.BackendServicePort;
import com.bancoldex.cobrojuridico.application.usecases.GetCasoCompletoUseCase;
import com.bancoldex.cobrojuridico.infrastructure.clients.SecurityApiClient;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly=true)
public class ListCasosConFiltrosUseCase {
    private final BackendServicePort backendServicePort;
    private final SecurityApiClient securityApiClient;
    private final GetCasoCompletoUseCase getCasoCompletoUseCase;

    public ListCasosConFiltrosUseCase(BackendServicePort backendServicePort, SecurityApiClient securityApiClient, GetCasoCompletoUseCase getCasoCompletoUseCase) {
        this.backendServicePort = backendServicePort;
        this.securityApiClient = securityApiClient;
        this.getCasoCompletoUseCase = getCasoCompletoUseCase;
    }

    public Map<String, Object> execute(Map<String, String> filtros, int page, int size, String userToken) {
        String token = this.securityApiClient.getApplicationToken();
        if (token == null) {
            throw new RuntimeException("Error al obtener token de aplicaci\u00f3n");
        }
        String endpoint = this.buildEndpointWithFilters(filtros, page, size);
        Map<String, Object> response = this.backendServicePort.forwardRequest(endpoint, "GET", null, token);
        if (!((Boolean)response.get("success")).booleanValue()) {
            throw new RuntimeException("Error al obtener casos: " + String.valueOf(response.get("message")));
        }
        Map data = (Map)response.get("data");
        List casos = (List)data.get("content");
        ArrayList<CasoCompletoDTO> casosCompletos = new ArrayList<CasoCompletoDTO>();
        int maxCasosCompletos = Math.min(casos.size(), 20);
        for (int i = 0; i < maxCasosCompletos; ++i) {
            Map caso = (Map)casos.get(i);
            String casoId = (String)caso.get("idCaso");
            try {
                CasoCompletoDTO casoCompleto = this.getCasoCompletoUseCase.execute(casoId, userToken);
                casosCompletos.add(casoCompleto);
                continue;
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        HashMap<String, Serializable> pageResult = new HashMap<String, Serializable>();
        pageResult.put("content", casosCompletos);
        pageResult.put("totalElements", (Serializable)data.get("totalElements"));
        pageResult.put("totalPages", (Serializable)data.get("totalPages"));
        pageResult.put("size", (Serializable)data.get("size"));
        pageResult.put("number", (Serializable)data.get("number"));
        pageResult.put("first", (Serializable)data.get("first"));
        pageResult.put("last", (Serializable)data.get("last"));
        pageResult.put("numberOfElements", Integer.valueOf(casosCompletos.size()));
        pageResult.put("empty", Boolean.valueOf(casosCompletos.isEmpty()));
        return Map.of("success", true, "data", pageResult);
    }

    private String buildEndpointWithFilters(Map<String, String> filtros, int page, int size) {
        StringBuilder endpoint = new StringBuilder("/casos?page=" + page + "&size=" + size);
        if (filtros != null) {
            if (filtros.containsKey("estado") && !filtros.get("estado").isEmpty()) {
                endpoint.append("&estado=").append(filtros.get("estado"));
            }
            if (filtros.containsKey("idAbogadoExterno") && !filtros.get("idAbogadoExterno").isEmpty()) {
                endpoint.append("&idAbogadoExterno=").append(filtros.get("idAbogadoExterno"));
            }
            if (filtros.containsKey("idTipoProceso") && !filtros.get("idTipoProceso").isEmpty()) {
                endpoint.append("&idTipoProceso=").append(filtros.get("idTipoProceso"));
            }
            if (filtros.containsKey("fechaInicioDesde") && !filtros.get("fechaInicioDesde").isEmpty()) {
                endpoint.append("&fechaInicioDesde=").append(filtros.get("fechaInicioDesde"));
            }
            if (filtros.containsKey("fechaInicioHasta") && !filtros.get("fechaInicioHasta").isEmpty()) {
                endpoint.append("&fechaInicioHasta=").append(filtros.get("fechaInicioHasta"));
            }
            if (filtros.containsKey("numCaso") && !filtros.get("numCaso").isEmpty()) {
                endpoint.append("&numCaso=").append(filtros.get("numCaso"));
            }
            if (filtros.containsKey("valorMinimo") && !filtros.get("valorMinimo").isEmpty()) {
                endpoint.append("&valorMinimo=").append(filtros.get("valorMinimo"));
            }
            if (filtros.containsKey("valorMaximo") && !filtros.get("valorMaximo").isEmpty()) {
                endpoint.append("&valorMaximo=").append(filtros.get("valorMaximo"));
            }
        }
        return endpoint.toString();
    }
}

