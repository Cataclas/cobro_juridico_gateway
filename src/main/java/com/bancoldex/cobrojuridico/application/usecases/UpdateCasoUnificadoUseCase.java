package com.bancoldex.cobrojuridico.application.usecases;

import com.bancoldex.cobrojuridico.application.dtos.CreateCasoUnificadoDTO;
import com.bancoldex.cobrojuridico.application.ports.BackendServicePort;
import com.bancoldex.cobrojuridico.infrastructure.clients.SecurityApiClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Caso de uso para actualizar caso unificado.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
@Transactional
public class UpdateCasoUnificadoUseCase {

    private final BackendServicePort backendServicePort;
    private final SecurityApiClient securityApiClient;

    public UpdateCasoUnificadoUseCase(BackendServicePort backendServicePort, 
                                    SecurityApiClient securityApiClient) {
        this.backendServicePort = backendServicePort;
        this.securityApiClient = securityApiClient;
    }

    public Map<String, Object> execute(String casoId, CreateCasoUnificadoDTO dto) {
        String applicationToken = securityApiClient.getApplicationToken();
        if (applicationToken == null) {
            return Map.of("success", false, "message", "Error al obtener token de aplicación");
        }

        try {
            // 1. Actualizar caso principal
            updateCaso(casoId, dto, applicationToken);

            // 2. Actualizar relaciones de avalistas
            if (dto.getAvalistas() != null) {
                updateAvalistasRelations(casoId, dto.getAvalistas(), applicationToken);
            }

            // 3. Actualizar relaciones de contratos
            if (dto.getContratos() != null) {
                updateContratosRelations(casoId, dto.getContratos(), applicationToken);
            }

            return Map.of("success", true, "message", "Caso actualizado exitosamente");

        } catch (Exception e) {
            return Map.of("success", false, "message", "Error al actualizar caso: " + e.getMessage());
        }
    }

    private void updateCaso(String casoId, CreateCasoUnificadoDTO dto, String token) {
        Map<String, Object> casoData = Map.of(
            "numCaso", dto.getNumCaso(),
            "descripcion", dto.getDescripcion() != null ? dto.getDescripcion() : "",
            "fechaInicio", dto.getFechaInicio(),
            "valorReclamado", dto.getValorReclamado(),
            "estado", dto.getEstado() != null ? dto.getEstado() : "ACTIVO",
            "idAbogadoExterno", dto.getIdAbogadoExterno()
        );

        backendServicePort.forwardRequest("/casos/" + casoId, "PUT", casoData, token);
    }

    private void updateAvalistasRelations(String casoId, List<CreateCasoUnificadoDTO.AvalistaDTO> avalistas, String token) {
        // Obtener relaciones actuales
        Map<String, Object> currentRelations = backendServicePort.forwardRequest("/avalistas-caso/caso/" + casoId, "GET", null, token);
        
        if ((Boolean) currentRelations.get("success") && currentRelations.get("data") != null) {
            List<Map<String, Object>> existingRelations = (List<Map<String, Object>>) currentRelations.get("data");
            
            // Desactivar relaciones existentes que no están en la nueva lista
            for (Map<String, Object> existing : existingRelations) {
                String existingAvalistaId = (String) existing.get("idAvalista");
                boolean stillExists = avalistas.stream()
                    .anyMatch(a -> existingAvalistaId.equals(a.getIdAvalista()) || 
                                 (a.getIdAvalista() == null && existingAvalistaId.equals(findAvalistaByDocument(a.getNumeroDocumento(), token))));
                
                if (!stillExists) {
                    String relationId = (String) existing.get("idAvalistasCaso");
                    backendServicePort.forwardRequest("/avalistas-caso/" + relationId, "DELETE", null, token);
                }
            }
        }

        // Crear o actualizar nuevas relaciones
        for (CreateCasoUnificadoDTO.AvalistaDTO avalista : avalistas) {
            String avalistaId = avalista.getIdAvalista() != null ? 
                avalista.getIdAvalista() : 
                findOrCreateAvalista(avalista, token);
            
            createOrUpdateAvalistaCaso(avalistaId, casoId, avalista.getPorcentajeAval(), token);
        }
    }

    private void updateContratosRelations(String casoId, List<CreateCasoUnificadoDTO.ContratoDTO> contratos, String token) {
        // Obtener relaciones actuales
        Map<String, Object> currentRelations = backendServicePort.forwardRequest("/contratos-caso/caso/" + casoId, "GET", null, token);
        
        if ((Boolean) currentRelations.get("success") && currentRelations.get("data") != null) {
            List<Map<String, Object>> existingRelations = (List<Map<String, Object>>) currentRelations.get("data");
            
            // Desactivar relaciones existentes que no están en la nueva lista
            for (Map<String, Object> existing : existingRelations) {
                String existingContratoId = (String) existing.get("idContrato");
                boolean stillExists = contratos.stream()
                    .anyMatch(c -> existingContratoId.equals(c.getIdContrato()) || 
                                 (c.getIdContrato() == null && existingContratoId.equals(findContratoByNumber(c.getNumContrato(), token))));
                
                if (!stillExists) {
                    String relationId = (String) existing.get("idContratoCaso");
                    backendServicePort.forwardRequest("/contratos-caso/" + relationId, "DELETE", null, token);
                }
            }
        }

        // Crear nuevas relaciones
        for (CreateCasoUnificadoDTO.ContratoDTO contrato : contratos) {
            String contratoId = contrato.getIdContrato() != null ? 
                contrato.getIdContrato() : 
                findOrCreateContrato(contrato, token);
            
            createContratoCasoIfNotExists(contratoId, casoId, token);
        }
    }

    private String findAvalistaByDocument(String numeroDocumento, String token) {
        try {
            Map<String, Object> response = backendServicePort.forwardRequest("/avalistas/documento/" + numeroDocumento, "GET", null, token);
            if ((Boolean) response.get("success") && response.get("data") != null) {
                return (String) ((Map<String, Object>) response.get("data")).get("idAvalista");
            }
        } catch (Exception e) {
            // Ignorar error
        }
        return null;
    }

    private String findContratoByNumber(String numContrato, String token) {
        try {
            Map<String, Object> response = backendServicePort.forwardRequest("/contratos/numero/" + numContrato, "GET", null, token);
            if ((Boolean) response.get("success") && response.get("data") != null) {
                return (String) ((Map<String, Object>) response.get("data")).get("idContrato");
            }
        } catch (Exception e) {
            // Ignorar error
        }
        return null;
    }

    private String findOrCreateAvalista(CreateCasoUnificadoDTO.AvalistaDTO dto, String token) {
        // Buscar existente
        if (dto.getNumeroDocumento() != null) {
            String existingId = findAvalistaByDocument(dto.getNumeroDocumento(), token);
            if (existingId != null) return existingId;
        }

        // Crear nuevo
        Map<String, Object> avalistaData = Map.of(
            "nombre", dto.getNombre(),
            "tipoDocumento", dto.getTipoDocumento() != null ? dto.getTipoDocumento() : "",
            "numeroDocumento", dto.getNumeroDocumento() != null ? dto.getNumeroDocumento() : ""
        );

        Map<String, Object> response = backendServicePort.forwardRequest("/avalistas", "POST", avalistaData, token);
        return (String) response.get("id");
    }

    private String findOrCreateContrato(CreateCasoUnificadoDTO.ContratoDTO dto, String token) {
        // Buscar existente
        String existingId = findContratoByNumber(dto.getNumContrato(), token);
        if (existingId != null) return existingId;

        // Crear nuevo
        Map<String, Object> contratoData = Map.of(
            "numContrato", dto.getNumContrato(),
            "claseContrato", dto.getClaseContrato() != null ? dto.getClaseContrato() : "",
            "descripcion", dto.getDescripcion() != null ? dto.getDescripcion() : ""
        );

        Map<String, Object> response = backendServicePort.forwardRequest("/contratos", "POST", contratoData, token);
        return (String) response.get("id");
    }

    private void createOrUpdateAvalistaCaso(String avalistaId, String casoId, java.math.BigDecimal porcentaje, String token) {
        Map<String, Object> avalistaCasoData = Map.of(
            "idAvalista", avalistaId,
            "idCaso", casoId,
            "porcentajeAval", porcentaje != null ? porcentaje : java.math.BigDecimal.ZERO
        );

        backendServicePort.forwardRequest("/avalistas-caso", "POST", avalistaCasoData, token);
    }

    private void createContratoCasoIfNotExists(String contratoId, String casoId, String token) {
        Map<String, Object> contratoCasoData = Map.of(
            "idContrato", contratoId,
            "idCaso", casoId
        );

        backendServicePort.forwardRequest("/contratos-caso", "POST", contratoCasoData, token);
    }
}