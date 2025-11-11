/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Service
 */
package com.bancoldex.cobrojuridico.application.usecases;

import com.bancoldex.cobrojuridico.application.dtos.ParametroDTO;
import com.bancoldex.cobrojuridico.application.ports.BackendServicePort;
import com.bancoldex.cobrojuridico.infrastructure.clients.SecurityApiClient;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class GetParametrosUseCase {
    private final BackendServicePort backendServicePort;
    private final SecurityApiClient securityApiClient;

    public GetParametrosUseCase(BackendServicePort backendServicePort, SecurityApiClient securityApiClient) {
        this.backendServicePort = backendServicePort;
        this.securityApiClient = securityApiClient;
    }

    public List<ParametroDTO> execute(String categoria) {
        String applicationToken = this.securityApiClient.getApplicationToken();
        if (applicationToken == null) {
            throw new RuntimeException("Error al obtener token de aplicaci\u00f3n");
        }
        try {
            Map<String, Object> response = this.backendServicePort.forwardRequest("/parametros/categoria/" + categoria, "GET", null, applicationToken);
            if (response != null && Boolean.TRUE.equals(response.get("success"))) {
                List<Map<String, Object>> parametros = (List<Map<String, Object>>)response.get("data");
                return parametros.stream().map(param -> new ParametroDTO((String)param.get("valorParametro"), (String)param.get("descripcion"), (Integer)param.get("orden"))).collect(Collectors.toList());
            }
            throw new RuntimeException("Error al obtener par\u00e1metros: " + String.valueOf(response.get("message")));
        }
        catch (Exception e) {
            throw new RuntimeException("Error al comunicarse con el backend: " + e.getMessage(), e);
        }
    }
}

