/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.stereotype.Service
 *  org.springframework.transaction.annotation.Transactional
 */
package com.bancoldex.cobrojuridico.application.usecases;

import com.bancoldex.cobrojuridico.application.ports.BackendServicePort;
import com.bancoldex.cobrojuridico.infrastructure.clients.SecurityApiClient;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly=true)
public class ListCasosUseCase {
    private static final Logger logger = LoggerFactory.getLogger(ListCasosUseCase.class);
    private final BackendServicePort backendServicePort;
    private final SecurityApiClient securityApiClient;

    public ListCasosUseCase(BackendServicePort backendServicePort, SecurityApiClient securityApiClient) {
        this.backendServicePort = backendServicePort;
        this.securityApiClient = securityApiClient;
    }

    public Map<String, Object> execute(int page, int size) {
        logger.info("Listando casos - page: {}, size: {}", (Object)page, (Object)size);
        String applicationToken = this.securityApiClient.getApplicationToken();
        if (applicationToken == null) {
            throw new RuntimeException("Error al obtener token de aplicaci\u00f3n");
        }
        String endpoint = String.format("/api/casos?page=%d&size=%d", page, size);
        Map<String, Object> response = this.backendServicePort.forwardRequest(endpoint, "GET", null, applicationToken);
        if (!((Boolean)response.get("success")).booleanValue()) {
            logger.error("Error al obtener lista de casos: {}", response.get("message"));
            throw new RuntimeException("Error al obtener lista de casos: " + String.valueOf(response.get("message")));
        }
        logger.info("Lista de casos obtenida exitosamente");
        return response;
    }

    public Map<String, Object> executeByNumCaso(String numCaso) {
        String applicationToken = this.securityApiClient.getApplicationToken();
        if (applicationToken == null) {
            throw new RuntimeException("Error al obtener token de aplicaci\u00f3n");
        }
        Map<String, Object> response = this.backendServicePort.forwardRequest("/casos/numero/" + numCaso, "GET", null, applicationToken);
        if (!((Boolean)response.get("success")).booleanValue()) {
            throw new RuntimeException("Error al buscar caso por n\u00famero");
        }
        return response;
    }
}

