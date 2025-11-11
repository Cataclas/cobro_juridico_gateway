/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Service
 *  org.springframework.transaction.annotation.Transactional
 */
package com.bancoldex.cobrojuridico.application.usecases;

import com.bancoldex.cobrojuridico.application.dtos.CasoResumenDTO;
import com.bancoldex.cobrojuridico.application.ports.AuthServicePort;
import com.bancoldex.cobrojuridico.application.ports.BackendServicePort;
import com.bancoldex.cobrojuridico.infrastructure.clients.SecurityApiClient;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly=true)
public class ListCasosResumenUseCase {
    private final BackendServicePort backendServicePort;
    private final AuthServicePort authServicePort;
    private final SecurityApiClient securityApiClient;

    public ListCasosResumenUseCase(BackendServicePort backendServicePort, AuthServicePort authServicePort, SecurityApiClient securityApiClient) {
        this.backendServicePort = backendServicePort;
        this.authServicePort = authServicePort;
        this.securityApiClient = securityApiClient;
    }

    public Map<String, Object> execute(String userToken, List<String> userRoles, String userId, int page, int size) {
        // Debug logs
        System.out.println("🔍 DEBUG - UserID: " + userId);
        System.out.println("🔍 DEBUG - UserRoles: " + userRoles);
        
        String appToken = this.securityApiClient.getApplicationToken();
        if (appToken == null) {
            throw new RuntimeException("Error al obtener token de aplicaci\u00f3n");
        }
        String endpoint = this.buildEndpointByRole(userRoles, userId, page, size);
        System.out.println("🔍 DEBUG - Endpoint construido: " + endpoint);
        Map<String, Object> response = this.backendServicePort.forwardRequest(endpoint, "GET", null, appToken);
        if (!((Boolean)response.get("success")).booleanValue()) {
            throw new RuntimeException("Error al obtener casos: " + String.valueOf(response.get("message")));
        }
        Map<String, Object> data = (Map<String, Object>)response.get("data");
        List<Map<String, Object>> casos = (List<Map<String, Object>>)data.get("content");
        Map<String, String> abogadosNombres = this.getAbogadosNombresEnBatch(casos, appToken, userToken);
        Map<String, String> accionesNombres = this.getAccionesNombresEnBatch(casos, appToken);
        Map<String, Map<String, String>> contrapartesInfo = this.getContrapartesInfoEnBatch(casos, appToken);
        ArrayList<CasoResumenDTO> casosResumen = new ArrayList<CasoResumenDTO>();
        for (Map<String, Object> caso : casos) {
            CasoResumenDTO resumen = this.mapToCasoResumenOptimizado(caso, abogadosNombres, accionesNombres, contrapartesInfo);
            if (resumen == null) continue;
            casosResumen.add(resumen);
        }
        HashMap<String, Serializable> pageResult = new HashMap<String, Serializable>();
        pageResult.put("content", casosResumen);
        pageResult.put("totalElements", (Serializable)data.get("totalElements"));
        pageResult.put("totalPages", (Serializable)data.get("totalPages"));
        pageResult.put("size", (Serializable)data.get("size"));
        pageResult.put("number", (Serializable)data.get("number"));
        pageResult.put("first", (Serializable)data.get("first"));
        pageResult.put("last", (Serializable)data.get("last"));
        pageResult.put("numberOfElements", Integer.valueOf(casosResumen.size()));
        pageResult.put("empty", Boolean.valueOf(casosResumen.isEmpty()));
        return Map.of("success", true, "data", pageResult);
    }

    private String buildEndpointByRole(List<String> userRoles, String userId, int page, int size) {
        StringBuilder endpoint = new StringBuilder("/casos?page=" + page + "&size=" + size);
        
        // ADMIN y ABOGADO_INTERNO ven todos los casos
        if (userRoles.contains("ADMIN") || userRoles.contains("ABOGADO_INTERNO")) {
            return endpoint.toString();
        }
        
        // ABOGADO_EXTERNO solo ve sus casos asignados y no borradores
        if (userRoles.contains("ABOGADO_EXTERNO")) {
            String abogadoExternoId = this.getAbogadoExternoByUserId(userId);
            if (abogadoExternoId != null) {
                endpoint.append("&idAbogadoExterno=").append(abogadoExternoId);
                endpoint.append("&borrador=N"); // Solo casos no borrador
            }
        }
        
        return endpoint.toString();
    }

    private String getAbogadoExternoByUserId(String userId) {
        try {
            String appToken = this.securityApiClient.getApplicationToken();
            Map<String, Object> response = this.backendServicePort.forwardRequest("/abogados-externos/usuario/" + userId, "GET", null, appToken);
            System.out.println("🔍 DEBUG - Response abogados-externos: " + response);
            
            if (((Boolean)response.get("success")).booleanValue() && response.get("data") != null) {
                Map<String, Object> abogado = (Map<String, Object>)response.get("data");
                String idAbogado = (String)abogado.get("idAbogadoExterno");
                System.out.println("🔍 DEBUG - ID Abogado encontrado: " + idAbogado);
                return idAbogado;
            }
        }
        catch (Exception exception) {
            System.out.println("🚨 ERROR - getAbogadoExternoByUserId: " + exception.getMessage());
        }
        System.out.println("🚨 WARNING - No se encontró abogado externo para usuario: " + userId);
        return null;
    }

    private CasoResumenDTO mapToCasoResumen(Map<String, Object> caso, String appToken, String userToken) {
        try {
            String abogadoExternoId;
            String contraparteId;
            CasoResumenDTO resumen = new CasoResumenDTO();
            resumen.setIdCaso((String)caso.get("idCaso"));
            resumen.setGrupo((String)caso.get("grupo"));
            resumen.setEstado((String)caso.get("estadoInventario"));
            Object fechaEnvio = caso.get("fecEnvioAbogadoExterno");
            resumen.setFechaEnvioAbogadoExterno(this.parseDate(fechaEnvio));
            String accionId = (String)caso.get("idAccion");
            if (accionId != null) {
                resumen.setAccion(this.getAccionNombre(accionId, appToken));
            }
            if ((contraparteId = (String)caso.get("idContraparte")) != null) {
                Map<String, String> contraparteInfo = this.getContraparteInfo(contraparteId, appToken);
                resumen.setContraparteNombre(contraparteInfo.get("nombre"));
                resumen.setContraparteIdentificacion(contraparteInfo.get("identificacion"));
            }
            if ((abogadoExternoId = (String)caso.get("idAbogadoExterno")) != null) {
                String nombreAbogado = this.getAbogadoExternoNombre(abogadoExternoId, appToken, userToken);
                resumen.setAbogadoExterno(nombreAbogado != null ? nombreAbogado : "Abogado no disponible");
            }
            return resumen;
        }
        catch (Exception e) {
            return null;
        }
    }

    private String getAccionNombre(String accionId, String token) {
        try {
            Map<String, Object> response = this.backendServicePort.forwardRequest("/acciones/" + accionId, "GET", null, token);
            if (((Boolean)response.get("success")).booleanValue()) {
                Map<String, Object> accion = (Map<String, Object>)response.get("data");
                return (String)accion.get("nombreAccion");
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return null;
    }

    private Map<String, String> getContraparteInfo(String contraparteId, String token) {
        HashMap<String, String> info = new HashMap<String, String>();
        try {
            Map<String, Object> response = this.backendServicePort.forwardRequest("/contrapartes/" + contraparteId, "GET", null, token);
            if (((Boolean)response.get("success")).booleanValue()) {
                Map<String, Object> contraparte = (Map<String, Object>)response.get("data");
                String nombre = (String)contraparte.get("razonSocial");
                if (nombre == null || nombre.trim().isEmpty()) {
                    nombre = (String)contraparte.get("nombreCompleto");
                }
                info.put("nombre", nombre);
                info.put("identificacion", (String)contraparte.get("numIdentificacion"));
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return info;
    }

    private String getAbogadoExternoNombre(String abogadoExternoId, String appToken, String userToken) {
        try {
            Map<String, Object> usuarioResponse;
            Map<String, Object> abogado;
            String usuarioId;
            Map<String, Object> response = this.backendServicePort.forwardRequest("/abogados-externos/" + abogadoExternoId, "GET", null, appToken);
            if (((Boolean)response.get("success")).booleanValue() && (usuarioId = (String)(abogado = (Map<String, Object>)response.get("data")).get("idUsuario")) != null && (usuarioResponse = this.authServicePort.forwardRequest("/users/" + usuarioId, "GET", null, userToken)) != null && ((Boolean)usuarioResponse.get("success")).booleanValue()) {
                Map<String, Object> usuario = (Map<String, Object>)usuarioResponse.get("data");
                String nombres = (String)usuario.get("nombres");
                String apellidos = (String)usuario.get("apellidos");
                return (nombres != null ? nombres : "") + " " + (apellidos != null ? apellidos : "");
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return null;
    }

    private Map<String, String> getAbogadosNombresEnBatch(List<Map<String, Object>> casos, String appToken, String userToken) {
        HashMap<String, String> abogadosNombres = new HashMap<String, String>();
        HashMap<String, String> usuariosIds = new HashMap<String, String>();
        for (Map<String, Object> map : casos) {
            String abogadoId = (String)map.get("idAbogadoExterno");
            if (abogadoId == null || usuariosIds.containsKey(abogadoId)) continue;
            try {
                Map<String, Object> abogado;
                String usuarioId;
                Map<String, Object> response = this.backendServicePort.forwardRequest("/abogados-externos/" + abogadoId, "GET", null, appToken);
                if (!((Boolean)response.get("success")).booleanValue() || (usuarioId = (String)(abogado = (Map<String, Object>)response.get("data")).get("idUsuario")) == null) continue;
                usuariosIds.put(abogadoId, usuarioId);
            }
            catch (Exception response) {}
        }
        for (Map.Entry entry : usuariosIds.entrySet()) {
            try {
                Map<String, Object> usuarioResponse = this.authServicePort.forwardRequest("/users/" + (String)entry.getValue(), "GET", null, userToken);
                if (usuarioResponse == null || !((Boolean)usuarioResponse.get("success")).booleanValue()) continue;
                Map<String, Object> usuario = (Map<String, Object>)usuarioResponse.get("data");
                String nombres = (String)usuario.get("nombres");
                String apellidos = (String)usuario.get("apellidos");
                String nombreCompleto = (nombres != null ? nombres : "") + " " + (apellidos != null ? apellidos : "");
                abogadosNombres.put((String)entry.getKey(), nombreCompleto.trim());
            }
            catch (Exception exception) {}
        }
        return abogadosNombres;
    }

    private Map<String, String> getAccionesNombresEnBatch(List<Map<String, Object>> casos, String appToken) {
        HashMap<String, String> accionesNombres = new HashMap<String, String>();
        for (Map<String, Object> caso : casos) {
            String accionId = (String)caso.get("idAccion");
            if (accionId == null || accionesNombres.containsKey(accionId)) continue;
            try {
                Map<String, Object> response = this.backendServicePort.forwardRequest("/acciones/" + accionId, "GET", null, appToken);
                if (!((Boolean)response.get("success")).booleanValue()) continue;
                Map<String, Object> accion = (Map<String, Object>)response.get("data");
                accionesNombres.put(accionId, (String)accion.get("nombreAccion"));
            }
            catch (Exception exception) {}
        }
        return accionesNombres;
    }

    private Map<String, Map<String, String>> getContrapartesInfoEnBatch(List<Map<String, Object>> casos, String appToken) {
        HashMap<String, Map<String, String>> contrapartesInfo = new HashMap<String, Map<String, String>>();
        for (Map<String, Object> caso : casos) {
            String casoId = (String)caso.get("idCaso");
            if (casoId == null || contrapartesInfo.containsKey(casoId)) continue;
            try {
                // Obtener contrapartes del caso
                Map<String, Object> contrapartesCasoResponse = this.backendServicePort.forwardRequest("/contrapartes-caso/caso/" + casoId, "GET", null, appToken);
                if (!((Boolean)contrapartesCasoResponse.get("success")).booleanValue()) continue;
                
                List<Map<String, Object>> contrapartesCaso = (List<Map<String, Object>>)contrapartesCasoResponse.get("data");
                if (contrapartesCaso == null || contrapartesCaso.isEmpty()) continue;
                
                // Obtener primera contraparte
                String contraparteId = (String)contrapartesCaso.get(0).get("idContraparte");
                Map<String, Object> contraparteResponse = this.backendServicePort.forwardRequest("/contrapartes/" + contraparteId, "GET", null, appToken);
                if (!((Boolean)contraparteResponse.get("success")).booleanValue()) continue;
                
                Map<String, Object> contraparte = (Map<String, Object>)contraparteResponse.get("data");
                String nombre = (String)contraparte.get("razonSocial");
                if (nombre == null || nombre.trim().isEmpty()) {
                    nombre = (String)contraparte.get("nombreCompleto");
                }
                HashMap<String, String> info = new HashMap<String, String>();
                info.put("nombre", nombre);
                info.put("identificacion", (String)contraparte.get("numIdentificacion"));
                contrapartesInfo.put(casoId, info);
            }
            catch (Exception exception) {}
        }
        return contrapartesInfo;
    }

    private CasoResumenDTO mapToCasoResumenOptimizado(Map<String, Object> caso, Map<String, String> abogadosNombres, Map<String, String> accionesNombres, Map<String, Map<String, String>> contrapartesInfo) {
        try {
            CasoResumenDTO resumen = new CasoResumenDTO();
            resumen.setIdCaso((String)caso.get("idCaso"));
            resumen.setNumCaso(this.parseLong(caso.get("numCaso")));
            resumen.setGrupo((String)caso.get("grupo"));
            resumen.setEstado((String)caso.get("estadoInventario"));
            resumen.setBorrador((String)caso.get("borrador"));
            
            Object fechaEnvio = caso.get("fechaEnvioAbogadoExterno");
            resumen.setFechaEnvioAbogadoExterno(this.parseDate(fechaEnvio));
            
            String accionId = (String)caso.get("idAccion");
            if (accionId != null) {
                resumen.setAccion(accionesNombres.get(accionId));
            }
            
            // Obtener contraparte info del mapa precargado
            String casoId = (String)caso.get("idCaso");
            Map<String, String> contraparteInfo = contrapartesInfo.get(casoId);
            if (contraparteInfo != null) {
                resumen.setContraparteNombre(contraparteInfo.get("nombre"));
                resumen.setContraparteIdentificacion(contraparteInfo.get("identificacion"));
            }
            
            String abogadoExternoId = (String)caso.get("idAbogadoExterno");
            if (abogadoExternoId != null) {
                String nombreAbogado = abogadosNombres.get(abogadoExternoId);
                resumen.setAbogadoExterno(nombreAbogado != null ? nombreAbogado : "Abogado no disponible");
            }
            
            return resumen;
        }
        catch (Exception e) {
            return null;
        }
    }

    private LocalDate parseDate(Object dateObj) {
        if (dateObj == null) {
            return null;
        }
        try {
            return LocalDate.parse(dateObj.toString());
        }
        catch (Exception e) {
            return null;
        }
    }

    private Long parseLong(Object value) {
        if (value == null) {
            return null;
        }
        try {
            if (value instanceof Number) {
                return ((Number) value).longValue();
            }
            return Long.valueOf(value.toString());
        }
        catch (Exception e) {
            return null;
        }
    }
}

