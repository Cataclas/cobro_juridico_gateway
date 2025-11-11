/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Service
 *  org.springframework.transaction.annotation.Transactional
 */
package com.bancoldex.cobrojuridico.application.usecases;

import com.bancoldex.cobrojuridico.application.dtos.UpdateCasoDTO;
import com.bancoldex.cobrojuridico.application.ports.BackendServicePort;
import com.bancoldex.cobrojuridico.infrastructure.clients.SecurityApiClient;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UpdateCasoConPermisosUseCase {
    private final BackendServicePort backendServicePort;
    private final SecurityApiClient securityApiClient;

    public UpdateCasoConPermisosUseCase(BackendServicePort backendServicePort, SecurityApiClient securityApiClient) {
        this.backendServicePort = backendServicePort;
        this.securityApiClient = securityApiClient;
    }

    public Map<String, Object> execute(String casoId, UpdateCasoDTO updateDTO, List<String> userRoles, String userId) {
        String appToken = this.securityApiClient.getApplicationToken();
        if (appToken == null) {
            throw new RuntimeException("Error al obtener token de aplicaci\u00f3n");
        }
        boolean todosActualizados = true;
        StringBuilder errores = new StringBuilder();
        if (userRoles.contains("ADMIN") || userRoles.contains("ABOGADO_INTERNO") || userRoles.contains("ROLE_ADMIN") || userRoles.contains("ADMINISTRADOR")) {
            try {
                Map<String, Object> response;
                Map<String, Object> casoUpdate = this.buildCasoUpdateRequest(updateDTO, userId);
                if (!casoUpdate.isEmpty() && !((Boolean)(response = this.backendServicePort.forwardRequest("/casos/" + casoId, "PUT", casoUpdate, appToken)).get("success")).booleanValue()) {
                    todosActualizados = false;
                    errores.append("Error actualizando caso: ").append(response.get("message")).append(". ");
                }
            }
            catch (Exception e) {
                todosActualizados = false;
                errores.append("Error actualizando caso: ").append(e.getMessage()).append(". ");
            }
        }
        if (updateDTO.getCampos() != null) {
            for (UpdateCasoDTO.CampoActualizacion campo : updateDTO.getCampos()) {
                if (!this.tienePermisoParaCampo(campo.getIdCampoEtapa(), userRoles, userId, appToken)) {
                    todosActualizados = false;
                    errores.append("Sin permisos para campo: ").append(campo.getIdCampoEtapa()).append(". ");
                    continue;
                }
                try {
                    Map<String, Object> response;
                    HashMap<String, String> updateRequest = new HashMap<String, String>();
                    updateRequest.put("valor", campo.getValor());
                    updateRequest.put("usuarioModificacion", userId);
                    String valorId = this.getValorCampoId(campo.getIdCampoEtapa(), casoId, appToken);
                    if (valorId == null || ((Boolean)(response = this.backendServicePort.forwardRequest("/valores-campos-etapa/" + valorId, "PUT", updateRequest, appToken)).get("success")).booleanValue()) continue;
                    todosActualizados = false;
                    errores.append("Error campo ").append(campo.getIdCampoEtapa()).append(": ").append(response.get("message")).append(". ");
                }
                catch (Exception e) {
                    todosActualizados = false;
                    errores.append("Error campo ").append(campo.getIdCampoEtapa()).append(": ").append(e.getMessage()).append(". ");
                }
            }
        }
        return Map.of("success", todosActualizados, "message", todosActualizados ? "Caso actualizado exitosamente" : errores.toString());
    }

    private boolean tienePermisoParaCampo(String idCampoEtapa, List<String> userRoles, String userId, String appToken) {
        try {
            Map<String, Object> campoEtapa;
            String rolResponsableId;
            Map<String, Object> response;
            System.out.println("\ud83d\udd0d DEBUG - Campo: " + idCampoEtapa + ", Roles usuario: " + String.valueOf(userRoles));
            if (userRoles.contains("ADMIN") || userRoles.contains("ABOGADO_INTERNO") || userRoles.contains("ROLE_ADMIN") || userRoles.contains("ADMINISTRADOR")) {
                System.out.println("\u2705 DEBUG - Usuario ADMIN detectado, permitiendo acceso");
                return true;
            }
            if (userRoles.contains("ABOGADO_EXTERNO") && ((Boolean)(response = this.backendServicePort.forwardRequest("/campos-etapa/" + idCampoEtapa, "GET", null, appToken)).get("success")).booleanValue() && (rolResponsableId = (String)(campoEtapa = (Map<String, Object>)response.get("data")).get("idRolResponsable")) != null) {
                String rolNombre = this.getRolNombre(rolResponsableId, appToken);
                return "ABOGADO_EXTERNO".equals(rolNombre);
            }
            System.out.println("\u274c DEBUG - Sin permisos para campo: " + idCampoEtapa);
            return false;
        }
        catch (Exception e) {
            System.out.println("\u26a0\ufe0f DEBUG - Error validando permisos: " + e.getMessage());
            return false;
        }
    }

    private String getValorCampoId(String idCampoEtapa, String casoId, String appToken) {
        try {
            Map<String, Object> response = this.backendServicePort.forwardRequest("/valores-campos-etapa/caso/" + casoId, "GET", null, appToken);
            if (((Boolean)response.get("success")).booleanValue()) {
                List<Map<String, Object>> valores = (List<Map<String, Object>>)response.get("data");
                for (Map<String, Object> valor : valores) {
                    if (!idCampoEtapa.equals(valor.get("idCamposEtapa"))) continue;
                    return (String)valor.get("idValor");
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return null;
    }

    private String getRolNombre(String rolId, String appToken) {
        try {
            Map<String, Object> response = this.backendServicePort.forwardRequest("/parametros/rol/" + rolId, "GET", null, appToken);
            if (((Boolean)response.get("success")).booleanValue()) {
                Map<String, Object> rol = (Map<String, Object>)response.get("data");
                return (String)rol.get("nombre");
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return null;
    }

    private Map<String, Object> buildCasoUpdateRequest(UpdateCasoDTO updateDTO, String userId) {
        HashMap<String, Object> updateRequest = new HashMap<String, Object>();
        if (updateDTO.getGrupo() != null) {
            updateRequest.put("grupo", updateDTO.getGrupo());
        }
        if (updateDTO.getJurisdiccion() != null) {
            updateRequest.put("jurisdiccion", updateDTO.getJurisdiccion());
        }
        if (updateDTO.getDescripcionActivo() != null) {
            updateRequest.put("descripcionActivo", updateDTO.getDescripcionActivo());
        }
        if (updateDTO.getFecRadicacionInterna() != null) {
            updateRequest.put("fechaRadicacionInterna", updateDTO.getFecRadicacionInterna());
        }
        if (updateDTO.getFecEnvioAbogadoExterno() != null) {
            updateRequest.put("fechaEnvioAbogadoExterno", updateDTO.getFecEnvioAbogadoExterno());
        }

        if (updateDTO.getValPretensiones() != null) {
            updateRequest.put("valorPretensiones", updateDTO.getValPretensiones());
        }
        if (updateDTO.getValProvision() != null) {
            updateRequest.put("valorProvision", updateDTO.getValProvision());
        }
        if (updateDTO.getValContingencia() != null) {
            updateRequest.put("valorContingencia", updateDTO.getValContingencia());
        }
        if (updateDTO.getCastigado() != null) {
            updateRequest.put("castigado", updateDTO.getCastigado());
        }
        if (updateDTO.getCalificacionRiesgo() != null) {
            updateRequest.put("calificacionRiesgo", updateDTO.getCalificacionRiesgo());
        }
        if (updateDTO.getIndice() != null) {
            updateRequest.put("indice", updateDTO.getIndice());
        }
        if (updateDTO.getObservaciones() != null) {
            updateRequest.put("observaciones", updateDTO.getObservaciones());
        }
        if (updateDTO.getFechaPresentacionDemanda() != null) {
            updateRequest.put("fechaPresentacionDemanda", updateDTO.getFechaPresentacionDemanda());
        }
        if (updateDTO.getAbogadoInterno() != null) {
            updateRequest.put("abogadoInterno", updateDTO.getAbogadoInterno());
        }
        if (updateDTO.getBorrador() != null) {
            updateRequest.put("borrador", updateDTO.getBorrador());
        }
        if (!updateRequest.isEmpty()) {
            updateRequest.put("usuarioModificacion", userId);
        }
        return updateRequest;
    }
}

