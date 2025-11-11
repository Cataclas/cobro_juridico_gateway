package com.bancoldex.cobrojuridico.application.usecases;

import com.bancoldex.cobrojuridico.application.ports.BackendServicePort;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class CreateEtapasCamposCasoUseCase {

    private final BackendServicePort backendServicePort;

    public CreateEtapasCamposCasoUseCase(BackendServicePort backendServicePort) {
        this.backendServicePort = backendServicePort;
    }

    public void execute(String idCaso, String idTipoProceso, String usuario) {
        String endpoint = String.format("/casos/%s/etapas-campos?idTipoProceso=%s", idCaso, idTipoProceso);
        
        Map<String, Object> response = backendServicePort.forwardRequest(
            endpoint, 
            "POST", 
            null, 
            null,
            usuario
        );
        
        Boolean success = (Boolean) response.get("success");
        if (success == null || !success) {
            String message = (String) response.get("message");
            throw new RuntimeException("Error al crear etapas y campos: " + message);
        }
    }
}