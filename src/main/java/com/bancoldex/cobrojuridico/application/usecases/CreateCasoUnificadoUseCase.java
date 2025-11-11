package com.bancoldex.cobrojuridico.application.usecases;

import com.bancoldex.cobrojuridico.application.dtos.CreateCasoUnificadoDTO;
import com.bancoldex.cobrojuridico.application.ports.BackendServicePort;
import com.bancoldex.cobrojuridico.application.usecases.ValidateEntidadesRelacionadasUseCase;
import com.bancoldex.cobrojuridico.infrastructure.clients.SecurityApiClient;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class CreateCasoUnificadoUseCase {
    private final BackendServicePort backendServicePort;
    private final SecurityApiClient securityApiClient;
    private final ValidateEntidadesRelacionadasUseCase validateEntidadesRelacionadasUseCase;
    private final ObjectMapper objectMapper;

    public CreateCasoUnificadoUseCase(BackendServicePort backendServicePort, 
                                    SecurityApiClient securityApiClient, 
                                    ValidateEntidadesRelacionadasUseCase validateEntidadesRelacionadasUseCase) {
        this.backendServicePort = backendServicePort;
        this.securityApiClient = securityApiClient;
        this.validateEntidadesRelacionadasUseCase = validateEntidadesRelacionadasUseCase;
        this.objectMapper = new ObjectMapper()
            .findAndRegisterModules()
            .disable(com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    public Map<String, Object> execute(CreateCasoUnificadoDTO dto, String usuario) {
        String applicationToken = securityApiClient.getApplicationToken();
        if (applicationToken == null) {
            return Map.of("success", false, "message", "Error al obtener token de aplicación");
        }

        List<String> erroresValidacion = validateEntidadesRelacionadasUseCase.execute(dto, applicationToken);
        if (!erroresValidacion.isEmpty()) {
            return Map.of(
                "success", false, 
                "message", "Errores de validación: " + String.join(", ", erroresValidacion), 
                "code", "VALIDATION_ERROR", 
                "errors", erroresValidacion
            );
        }

        try {
            String casoId = createCaso(dto, applicationToken, usuario);
            Map<String, Object> result = new HashMap<>();
            result.put("casoId", casoId);
            
            return Map.of(
                "success", true, 
                "message", "Caso creado exitosamente", 
                "data", result
            );
        } catch (Exception e) {
            return Map.of(
                "success", false, 
                "message", "Error al crear caso: " + e.getMessage(), 
                "code", "INTERNAL_ERROR"
            );
        }
    }

    private String createCaso(CreateCasoUnificadoDTO dto, String token, String usuario) {
        // Convertir DTO a Map para soportar campos dinámicos
        Map<String, Object> requestData = objectMapper.convertValue(dto, Map.class);
        
        Map<String, Object> response = backendServicePort.forwardRequest(
            "/casos/completo", 
            "POST", 
            requestData, 
            token, 
            usuario
        );
        
        return (String) response.get("id");
    }
}