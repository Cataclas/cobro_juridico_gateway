/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Service
 *  org.springframework.transaction.annotation.Transactional
 */
package com.bancoldex.cobrojuridico.application.usecases;

import com.bancoldex.cobrojuridico.application.dtos.CreateCasoUnificadoDTO;
import com.bancoldex.cobrojuridico.application.ports.BackendServicePort;
import com.bancoldex.cobrojuridico.infrastructure.clients.SecurityApiClient;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UpdateCasoUnificadoUseCase {
    private final BackendServicePort backendServicePort;
    private final SecurityApiClient securityApiClient;

    public UpdateCasoUnificadoUseCase(BackendServicePort backendServicePort, SecurityApiClient securityApiClient) {
        this.backendServicePort = backendServicePort;
        this.securityApiClient = securityApiClient;
    }

    public Map<String, Object> execute(String casoId, CreateCasoUnificadoDTO dto) {
        String applicationToken = this.securityApiClient.getApplicationToken();
        if (applicationToken == null) {
            return Map.of("success", false, "message", "Error al obtener token de aplicaci\u00f3n");
        }
        try {
            this.updateCaso(casoId, dto, applicationToken);
            if (dto.getAvalistas() != null) {
                this.updateAvalistasRelations(casoId, dto.getAvalistas(), applicationToken);
            }
            if (dto.getContratos() != null) {
                this.updateContratosRelations(casoId, dto.getContratos(), applicationToken);
            }
            return Map.of("success", true, "message", "Caso actualizado exitosamente");
        }
        catch (Exception e) {
            return Map.of("success", false, "message", "Error al actualizar caso: " + e.getMessage());
        }
    }

    private void updateCaso(String casoId, CreateCasoUnificadoDTO dto, String token) {
        HashMap<String, Object> casoData = new HashMap<String, Object>();
        if (dto.getIdTipoProceso() != null) {
            casoData.put("idTipoProceso", dto.getIdTipoProceso());
        }
        if (dto.getIdAccion() != null) {
            casoData.put("idAccion", dto.getIdAccion());
        }
        if (dto.getGrupo() != null) {
            casoData.put("grupo", dto.getGrupo());
        }
        if (dto.getJurisdiccion() != null) {
            casoData.put("jurisdiccion", dto.getJurisdiccion());
        }
        if (dto.getDescripcionActivo() != null) {
            casoData.put("descripcionActivo", dto.getDescripcionActivo());
        }
        if (dto.getIdAbogadoExterno() != null) {
            casoData.put("idAbogadoExterno", dto.getIdAbogadoExterno());
        }
        if (dto.getFecRadicacionInterna() != null) {
            casoData.put("fecRadicacionInterna", dto.getFecRadicacionInterna());
        }
        if (dto.getFecEnvioAbogadoExterno() != null) {
            casoData.put("fecEnvioAbogadoExterno", dto.getFecEnvioAbogadoExterno());
        }
        
        if (dto.getValPretensiones() != null) {
            casoData.put("valPretensiones", dto.getValPretensiones());
        }
        if (dto.getValProvision() != null) {
            casoData.put("valProvision", dto.getValProvision());
        }
        if (dto.getValContingencia() != null) {
            casoData.put("valContingencia", dto.getValContingencia());
        }
        if (dto.getCastigado() != null) {
            casoData.put("castigado", dto.getCastigado());
        }
        if (dto.getCalificacionRiesgo() != null) {
            casoData.put("calificacionRiesgo", dto.getCalificacionRiesgo());
        }
        if (dto.getIndice() != null) {
            casoData.put("indice", dto.getIndice());
        }
        if (dto.getIdCiudad() != null) {
            casoData.put("idCiudad", dto.getIdCiudad());
        }
        if (dto.getObservaciones() != null) {
            casoData.put("observaciones", dto.getObservaciones());
        }
        if (dto.getFechaPresentacionDemanda() != null) {
            casoData.put("fechaPresentacionDemanda", dto.getFechaPresentacionDemanda());
        }
        if (dto.getAbogadoInterno() != null) {
            casoData.put("abogadoInterno", dto.getAbogadoInterno());
        }
        if (dto.getBorrador() != null) {
            casoData.put("borrador", dto.getBorrador());
        }
        this.backendServicePort.forwardRequest("/casos/" + casoId, "PUT", casoData, token);
    }

    private void updateAvalistasRelations(String casoId, List<CreateCasoUnificadoDTO.AvalistaDTO> avalistas, String token) {
        Map<String, Object> currentRelations = this.backendServicePort.forwardRequest("/avalistas-caso/caso/" + casoId, "GET", null, token);
        if (((Boolean)currentRelations.get("success")).booleanValue() && currentRelations.get("data") != null) {
            List<Map<String, Object>> existingRelations = (List<Map<String, Object>>)currentRelations.get("data");
            for (Map<String, Object> existing : existingRelations) {
                String existingAvalistaId = (String)existing.get("idAvalista");
                boolean stillExists = avalistas.stream().anyMatch(a -> existingAvalistaId.equals(a.getIdAvalista()) || a.getIdAvalista() == null && existingAvalistaId.equals(this.findAvalistaByDocument(a.getNumIdentificacion(), token)));
                if (stillExists) continue;
                String relationId = (String)existing.get("idAvalistasCaso");
                this.backendServicePort.forwardRequest("/avalistas-caso/" + relationId, "DELETE", null, token);
            }
        }
        for (CreateCasoUnificadoDTO.AvalistaDTO avalista : avalistas) {
            String avalistaId = avalista.getIdAvalista() != null ? avalista.getIdAvalista() : this.findOrCreateAvalista(avalista, token);
            this.createOrUpdateAvalistaCaso(avalistaId, casoId, token);
        }
    }

    private void updateContratosRelations(String casoId, List<CreateCasoUnificadoDTO.ContratoDTO> contratos, String token) {
        Map<String, Object> currentRelations = this.backendServicePort.forwardRequest("/contratos-caso/caso/" + casoId, "GET", null, token);
        if (((Boolean)currentRelations.get("success")).booleanValue() && currentRelations.get("data") != null) {
            List<Map<String, Object>> existingRelations = (List<Map<String, Object>>)currentRelations.get("data");
            for (Map<String, Object> existing : existingRelations) {
                String existingContratoId = (String)existing.get("idContrato");
                boolean stillExists = contratos.stream().anyMatch(c -> existingContratoId.equals(c.getIdContrato()) || c.getIdContrato() == null && existingContratoId.equals(this.findContratoByNumber(c.getNumContrato(), token)));
                if (stillExists) continue;
                String relationId = (String)existing.get("idContratoCaso");
                this.backendServicePort.forwardRequest("/contratos-caso/" + relationId, "DELETE", null, token);
            }
        }
        for (CreateCasoUnificadoDTO.ContratoDTO contrato : contratos) {
            String contratoId = contrato.getIdContrato() != null ? contrato.getIdContrato() : this.findOrCreateContrato(contrato, token);
            this.createContratoCasoIfNotExists(contratoId, casoId, token);
        }
    }

    private String findAvalistaByDocument(String numIdentificacion, String token) {
        try {
            Map<String, Object> response = this.backendServicePort.forwardRequest("/avalistas/identificacion/CC/" + numIdentificacion, "GET", null, token);
            if (((Boolean)response.get("success")).booleanValue() && response.get("data") != null) {
                return (String)((Map<String, Object>)response.get("data")).get("idAvalista");
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return null;
    }

    private String findContratoByNumber(String numContrato, String token) {
        try {
            Map<String, Object> response = this.backendServicePort.forwardRequest("/contratos/numero/" + numContrato, "GET", null, token);
            if (((Boolean)response.get("success")).booleanValue() && response.get("data") != null) {
                return (String)((Map<String, Object>)response.get("data")).get("idContrato");
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return null;
    }

    private String findOrCreateAvalista(CreateCasoUnificadoDTO.AvalistaDTO dto, String token) {
        String existingId;
        if (dto.getNumIdentificacion() != null && (existingId = this.findAvalistaByDocument(dto.getNumIdentificacion(), token)) != null) {
            return existingId;
        }
        HashMap<String, String> avalistaData = new HashMap<String, String>();
        avalistaData.put("tipoIdentificacion", dto.getTipoIdentificacion());
        avalistaData.put("numIdentificacion", dto.getNumIdentificacion());

        if (dto.getNombreCompleto() != null) {
            avalistaData.put("nombreCompleto", dto.getNombreCompleto());
        }
        Map<String, Object> response = this.backendServicePort.forwardRequest("/avalistas", "POST", avalistaData, token);
        return (String)((Map<String, Object>)response.get("data")).get("id");
    }

    private String findOrCreateContrato(CreateCasoUnificadoDTO.ContratoDTO dto, String token) {
        String existingId = this.findContratoByNumber(dto.getNumContrato(), token);
        if (existingId != null) {
            return existingId;
        }
        Map<String, String> contratoData = Map.of("claseContrato", dto.getClaseContrato(), "numContrato", dto.getNumContrato());
        Map<String, Object> response = this.backendServicePort.forwardRequest("/contratos", "POST", contratoData, token);
        return (String)((Map<String, Object>)response.get("data")).get("id");
    }

    private void createOrUpdateAvalistaCaso(String avalistaId, String casoId, String token) {
        Map<String, String> avalistaCasoData = Map.of("idAvalista", avalistaId, "idCaso", casoId);
        this.backendServicePort.forwardRequest("/avalistas-caso", "POST", avalistaCasoData, token);
    }

    private void createContratoCasoIfNotExists(String contratoId, String casoId, String token) {
        Map<String, String> contratoCasoData = Map.of("idContrato", contratoId, "idCaso", casoId);
        this.backendServicePort.forwardRequest("/contratos-caso", "POST", contratoCasoData, token);
    }
}

