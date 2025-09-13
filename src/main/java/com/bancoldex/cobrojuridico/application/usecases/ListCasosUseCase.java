package com.bancoldex.cobrojuridico.application.usecases;

import com.bancoldex.cobrojuridico.application.ports.BackendServicePort;
import com.bancoldex.cobrojuridico.infrastructure.clients.SecurityApiClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

/**
 * Caso de uso para listar casos.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
@Transactional(readOnly = true)
public class ListCasosUseCase {

    private static final Logger logger = LoggerFactory.getLogger(ListCasosUseCase.class);
    
    private final BackendServicePort backendServicePort;
    private final SecurityApiClient securityApiClient;

    public ListCasosUseCase(BackendServicePort backendServicePort, 
                          SecurityApiClient securityApiClient) {
        this.backendServicePort = backendServicePort;
        this.securityApiClient = securityApiClient;
    }

    public Map<String, Object> execute(int page, int size) {
        logger.info("Listando casos - page: {}, size: {}", page, size);
        
        String applicationToken = securityApiClient.getApplicationToken();
        if (applicationToken == null) {
            throw new RuntimeException("Error al obtener token de aplicación");
        }

        String endpoint = String.format("/api/casos?page=%d&size=%d", page, size);
        Map<String, Object> response = backendServicePort.forwardRequest(endpoint, "GET", null, applicationToken);
        
        if (!(Boolean) response.get("success")) {
            logger.error("Error al obtener lista de casos: {}", response.get("message"));
            throw new RuntimeException("Error al obtener lista de casos: " + response.get("message"));
        }

        logger.info("Lista de casos obtenida exitosamente");
        return response;
    }

    public Map<String, Object> executeByNumCaso(String numCaso) {
        String applicationToken = securityApiClient.getApplicationToken();
        if (applicationToken == null) {
            throw new RuntimeException("Error al obtener token de aplicación");
        }

        Map<String, Object> response = backendServicePort.forwardRequest("/casos/numero/" + numCaso, "GET", null, applicationToken);
        
        if (!(Boolean) response.get("success")) {
            throw new RuntimeException("Error al buscar caso por número");
        }

        return response;
    }
}