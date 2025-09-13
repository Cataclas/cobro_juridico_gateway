package com.bancoldex.cobrojuridico.application.usecases;

import com.bancoldex.cobrojuridico.application.dtos.CreateCasoUnificadoDTO;
import com.bancoldex.cobrojuridico.application.ports.BackendServicePort;
import com.bancoldex.cobrojuridico.infrastructure.clients.SecurityApiClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

/**
 * Caso de uso para crear caso unificado.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
@Transactional
public class CreateCasoUnificadoUseCase {

    private final BackendServicePort backendServicePort;
    private final SecurityApiClient securityApiClient;

    public CreateCasoUnificadoUseCase(BackendServicePort backendServicePort, 
                                    SecurityApiClient securityApiClient) {
        this.backendServicePort = backendServicePort;
        this.securityApiClient = securityApiClient;
    }

    public Map<String, Object> execute(CreateCasoUnificadoDTO dto) {
        String applicationToken = securityApiClient.getApplicationToken();
        if (applicationToken == null) {
            return Map.of("success", false, "message", "Error al obtener token de aplicación");
        }

        Map<String, String> createdIds = new HashMap<>();

        try {
            // 1. Crear caso
            String casoId = createCaso(dto, applicationToken);
            createdIds.put("casoId", casoId);

            // 2. Crear contrapartes y relacionarlas
            if (dto.getContrapartes() != null) {
                for (CreateCasoUnificadoDTO.ContraparteDTO contraparte : dto.getContrapartes()) {
                    String contraparteId = createContraparte(contraparte, applicationToken);
                    createdIds.put("contraparteId_" + contraparte.getNombre(), contraparteId);
                }
            }

            // 3. Crear avalistas y relacionarlos
            if (dto.getAvalistas() != null) {
                for (CreateCasoUnificadoDTO.AvalistaDTO avalista : dto.getAvalistas()) {
                    String avalistaId = createAvalista(avalista, applicationToken);
                    createAvalistaCaso(avalistaId, casoId, avalista.getPorcentajeAval(), applicationToken);
                    createdIds.put("avalistaId_" + avalista.getNombre(), avalistaId);
                }
            }

            // 4. Crear contratos y relacionarlos
            if (dto.getContratos() != null) {
                for (CreateCasoUnificadoDTO.ContratoDTO contrato : dto.getContratos()) {
                    String contratoId = createContrato(contrato, applicationToken);
                    createContratoCaso(contratoId, casoId, applicationToken);
                    createdIds.put("contratoId_" + contrato.getNumContrato(), contratoId);
                }
            }

            // 5. Crear FNG si existe
            if (dto.getFng() != null) {
                String fngId = createFNG(dto.getFng(), applicationToken);
                createdIds.put("fngId", fngId);
            }

            return Map.of("success", true, "message", "Caso creado exitosamente", "data", createdIds);

        } catch (Exception e) {
            return Map.of("success", false, "message", "Error al crear caso: " + e.getMessage());
        }
    }

    private String createCaso(CreateCasoUnificadoDTO dto, String token) {
        Map<String, Object> casoData = Map.of(
            "numCaso", dto.getNumCaso(),
            "descripcion", dto.getDescripcion() != null ? dto.getDescripcion() : "",
            "fechaInicio", dto.getFechaInicio(),
            "valorReclamado", dto.getValorReclamado(),
            "estado", dto.getEstado() != null ? dto.getEstado() : "ACTIVO",
            "idAbogadoExterno", dto.getIdAbogadoExterno()
        );

        Map<String, Object> response = backendServicePort.forwardRequest("/casos", "POST", casoData, token);
        return (String) ((Map<String, Object>) response.get("data")).get("id");
    }

    private String createContraparte(CreateCasoUnificadoDTO.ContraparteDTO dto, String token) {
        // Si se proporciona ID existente, usarlo
        if (dto.getIdContraparte() != null && !dto.getIdContraparte().isEmpty()) {
            return dto.getIdContraparte();
        }

        // Buscar por número de documento si existe
        if (dto.getNumeroDocumento() != null && !dto.getNumeroDocumento().isEmpty()) {
            Map<String, Object> searchResponse = backendServicePort.forwardRequest(
                "/contrapartes/documento/" + dto.getNumeroDocumento(), "GET", null, token);
            
            if ((Boolean) searchResponse.get("success") && searchResponse.get("data") != null) {
                return (String) ((Map<String, Object>) searchResponse.get("data")).get("idContraparte");
            }
        }

        // Si no existe, crear nueva
        Map<String, Object> contraparteData = Map.of(
            "nombre", dto.getNombre(),
            "tipoDocumento", dto.getTipoDocumento() != null ? dto.getTipoDocumento() : "",
            "numeroDocumento", dto.getNumeroDocumento() != null ? dto.getNumeroDocumento() : "",
            "telefono", dto.getTelefono() != null ? dto.getTelefono() : "",
            "email", dto.getEmail() != null ? dto.getEmail() : "",
            "direccion", dto.getDireccion() != null ? dto.getDireccion() : ""
        );

        Map<String, Object> response = backendServicePort.forwardRequest("/contrapartes", "POST", contraparteData, token);
        return (String) response.get("id");
    }

    private String createAvalista(CreateCasoUnificadoDTO.AvalistaDTO dto, String token) {
        // Buscar por número de documento si existe
        if (dto.getNumeroDocumento() != null && !dto.getNumeroDocumento().isEmpty()) {
            Map<String, Object> searchResponse = backendServicePort.forwardRequest(
                "/avalistas/documento/" + dto.getNumeroDocumento(), "GET", null, token);
            
            if ((Boolean) searchResponse.get("success") && searchResponse.get("data") != null) {
                return (String) ((Map<String, Object>) searchResponse.get("data")).get("idAvalista");
            }
        }

        // Si no existe, crear nuevo
        Map<String, Object> avalistaData = Map.of(
            "nombre", dto.getNombre(),
            "tipoDocumento", dto.getTipoDocumento() != null ? dto.getTipoDocumento() : "",
            "numeroDocumento", dto.getNumeroDocumento() != null ? dto.getNumeroDocumento() : ""
        );

        Map<String, Object> response = backendServicePort.forwardRequest("/avalistas", "POST", avalistaData, token);
        return (String) response.get("id");
    }

    private void createAvalistaCaso(String avalistaId, String casoId, java.math.BigDecimal porcentaje, String token) {
        // Verificar si la relación ya existe
        Map<String, Object> existingRelations = backendServicePort.forwardRequest(
            "/avalistas-caso/caso/" + casoId, "GET", null, token);
        
        if ((Boolean) existingRelations.get("success") && existingRelations.get("data") != null) {
            java.util.List<Map<String, Object>> relations = (java.util.List<Map<String, Object>>) existingRelations.get("data");
            boolean relationExists = relations.stream()
                .anyMatch(rel -> avalistaId.equals(rel.get("idAvalista")));
            
            if (relationExists) {
                return; // Relación ya existe, no crear duplicada
            }
        }

        // Crear nueva relación
        Map<String, Object> avalistaCasoData = Map.of(
            "idAvalista", avalistaId,
            "idCaso", casoId,
            "porcentajeAval", porcentaje != null ? porcentaje : java.math.BigDecimal.ZERO
        );

        backendServicePort.forwardRequest("/avalistas-caso", "POST", avalistaCasoData, token);
    }

    private String createContrato(CreateCasoUnificadoDTO.ContratoDTO dto, String token) {
        // Buscar por número de contrato si existe
        Map<String, Object> searchResponse = backendServicePort.forwardRequest(
            "/contratos/numero/" + dto.getNumContrato(), "GET", null, token);
        
        if ((Boolean) searchResponse.get("success") && searchResponse.get("data") != null) {
            return (String) ((Map<String, Object>) searchResponse.get("data")).get("idContrato");
        }

        // Si no existe, crear nuevo
        Map<String, Object> contratoData = Map.of(
            "numContrato", dto.getNumContrato(),
            "claseContrato", dto.getClaseContrato() != null ? dto.getClaseContrato() : "",
            "descripcion", dto.getDescripcion() != null ? dto.getDescripcion() : ""
        );

        Map<String, Object> response = backendServicePort.forwardRequest("/contratos", "POST", contratoData, token);
        return (String) response.get("id");
    }

    private void createContratoCaso(String contratoId, String casoId, String token) {
        // Verificar si la relación ya existe
        Map<String, Object> existingRelations = backendServicePort.forwardRequest(
            "/contratos-caso/caso/" + casoId, "GET", null, token);
        
        if ((Boolean) existingRelations.get("success") && existingRelations.get("data") != null) {
            java.util.List<Map<String, Object>> relations = (java.util.List<Map<String, Object>>) existingRelations.get("data");
            boolean relationExists = relations.stream()
                .anyMatch(rel -> contratoId.equals(rel.get("idContrato")));
            
            if (relationExists) {
                return; // Relación ya existe, no crear duplicada
            }
        }

        // Crear nueva relación
        Map<String, Object> contratoCasoData = Map.of(
            "idContrato", contratoId,
            "idCaso", casoId
        );

        backendServicePort.forwardRequest("/contratos-caso", "POST", contratoCasoData, token);
    }

    private String createFNG(CreateCasoUnificadoDTO.FNGDTO dto, String token) {
        // Buscar por número FNG si existe
        Map<String, Object> searchResponse = backendServicePort.forwardRequest(
            "/fng/numero/" + dto.getNumeroFNG(), "GET", null, token);
        
        if ((Boolean) searchResponse.get("success") && searchResponse.get("data") != null) {
            return (String) ((Map<String, Object>) searchResponse.get("data")).get("idFNG");
        }

        // Si no existe, crear nuevo
        Map<String, Object> fngData = Map.of(
            "numeroFNG", dto.getNumeroFNG(),
            "descripcion", dto.getDescripcion() != null ? dto.getDescripcion() : "",
            "valorGarantia", dto.getValorGarantia() != null ? dto.getValorGarantia() : java.math.BigDecimal.ZERO
        );

        Map<String, Object> response = backendServicePort.forwardRequest("/fng", "POST", fngData, token);
        return (String) response.get("id");
    }
}