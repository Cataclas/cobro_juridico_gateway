/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Service
 *  org.springframework.transaction.annotation.Transactional
 */
package com.bancoldex.cobrojuridico.application.usecases;

import com.bancoldex.cobrojuridico.application.dtos.TrazabilidadCasoDTO;
import com.bancoldex.cobrojuridico.application.ports.BackendServicePort;
import com.bancoldex.cobrojuridico.infrastructure.clients.SecurityApiClient;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly=true)
public class GetTrazabilidadCasosUseCase {
    private final BackendServicePort backendServicePort;
    private final SecurityApiClient securityApiClient;

    public GetTrazabilidadCasosUseCase(BackendServicePort backendServicePort, SecurityApiClient securityApiClient) {
        this.backendServicePort = backendServicePort;
        this.securityApiClient = securityApiClient;
    }

    public Map<String, Object> execute(int page, int size) {
        String appToken = this.securityApiClient.getApplicationToken();
        if (appToken == null) {
            throw new RuntimeException("Error al obtener token de aplicaci\u00f3n");
        }
        String endpoint = "/historico-valores-campos?page=" + page + "&size=" + size;
        Map<String, Object> response = this.backendServicePort.forwardRequest(endpoint, "GET", null, appToken);
        if (!((Boolean)response.get("success")).booleanValue()) {
            throw new RuntimeException("Error al obtener hist\u00f3rico: " + String.valueOf(response.get("message")));
        }
        Map<String, Object> data = (Map<String, Object>)response.get("data");
        List<Map<String, Object>> historicos = (List<Map<String, Object>>)data.get("content");
        ArrayList<TrazabilidadCasoDTO> trazabilidad = new ArrayList<TrazabilidadCasoDTO>();
        for (Map<String, Object> historico : historicos) {
            try {
                TrazabilidadCasoDTO item = this.buildTrazabilidadItem(historico, appToken);
                if (item == null) continue;
                trazabilidad.add(item);
            }
            catch (Exception exception) {}
        }
        Map<String, Object> result = Map.of("content", trazabilidad, "totalElements", data.get("totalElements"), "totalPages", data.get("totalPages"), "size", data.get("size"), "number", data.get("number"), "first", data.get("first"), "last", data.get("last"));
        return Map.of("success", true, "data", result);
    }

    public Map<String, Object> executeWithDescription(int page, int size) {
        Map<String, Object> response = this.execute(page, size);
        if (((Boolean)response.get("success")).booleanValue()) {
            Map<String, Object> data = (Map<String, Object>)response.get("data");
            List<TrazabilidadCasoDTO> items = (List<TrazabilidadCasoDTO>)data.get("content");
            List<String> descripciones = items.stream().map(TrazabilidadCasoDTO::generarDescripcion).toList();
            Map<String, Object> result = Map.of("trazabilidad", items, "descripciones", descripciones, "totalElements", data.get("totalElements"), "totalPages", data.get("totalPages"), "size", data.get("size"), "number", data.get("number"));
            return Map.of("success", true, "data", result);
        }
        return response;
    }

    private TrazabilidadCasoDTO buildTrazabilidadItem(Map<String, Object> historico, String token) {
        String idCaso = (String)historico.get("idCaso");
        if (idCaso == null) {
            return null;
        }
        TrazabilidadCasoDTO item = new TrazabilidadCasoDTO();
        item.setFechaModificacion(historico.get("fechaCambio"));
        item.setTipoOperacion((String)historico.get("tipoOperacion"));
        item.setValorAnterior((String)historico.get("valorAnterior"));
        item.setValorNuevo((String)historico.get("valorNuevo"));
        item.setNombreCampo((String)historico.get("nombreCampo"));
        try {
            Map<String, Object> casoResponse = this.backendServicePort.forwardRequest("/casos/" + idCaso, "GET", null, token);
            if (((Boolean)casoResponse.get("success")).booleanValue()) {
                String nombreEtapa;
                String abogadoId;
                Map<String, Object> caso = (Map<String, Object>)casoResponse.get("data");
                String contraparteId = (String)caso.get("idContraparte");
                if (contraparteId != null) {
                    item.setIdContraparte(contraparteId);
                    this.setContraparteInfo(item, contraparteId, token);
                }
                if ((abogadoId = (String)caso.get("idAbogadoExterno")) != null) {
                    item.setNombreAbogado(this.getAbogadoNombreReal(abogadoId, token));
                }
                if ((nombreEtapa = (String)historico.get("nombreEtapa")) != null && !nombreEtapa.isEmpty()) {
                    item.setNombreEtapa(nombreEtapa);
                } else {
                    String idEtapaCaso = (String)historico.get("idEtapaCaso");
                    if (idEtapaCaso != null) {
                        item.setNombreEtapa(this.getEtapaNombre(idEtapaCaso, token));
                    } else {
                        String idValorCampoEtapa = (String)historico.get("idValorCampoEtapa");
                        if (idValorCampoEtapa != null) {
                            item.setNombreEtapa(this.getEtapaNombreFromValor(idValorCampoEtapa, token));
                        } else {
                            item.setNombreEtapa("Etapa no identificada");
                        }
                    }
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return item;
    }

    private void setContraparteInfo(TrazabilidadCasoDTO item, String contraparteId, String token) {
        try {
            Map<String, Object> response = this.backendServicePort.forwardRequest("/contrapartes/" + contraparteId, "GET", null, token);
            if (((Boolean)response.get("success")).booleanValue()) {
                Map<String, Object> contraparte = (Map<String, Object>)response.get("data");
                String nombre = (String)contraparte.get("nombreCompleto");
                if (nombre == null) {
                    nombre = (String)contraparte.get("razonSocial");
                }
                item.setNombreContraparte((String)(nombre != null ? nombre : "Contraparte " + contraparteId));
                String nit = (String)contraparte.get("numIdentificacion");
                item.setNitContraparte(nit != null ? nit : "N/A");
            } else {
                item.setNombreContraparte("Contraparte " + contraparteId);
                item.setNitContraparte("N/A");
            }
        }
        catch (Exception e) {
            item.setNombreContraparte("Contraparte " + contraparteId);
            item.setNitContraparte("N/A");
        }
    }

    private String getAbogadoNombreReal(String abogadoId, String token) {
        block9: {
            try {
                String nombreAbogado;
                Map<String, Object> abogadoResponse = this.backendServicePort.forwardRequest("/abogados-externos/" + abogadoId, "GET", null, token);
                if (!((Boolean)abogadoResponse.get("success")).booleanValue()) break block9;
                Map<String, Object> abogado = (Map<String, Object>)abogadoResponse.get("data");
                String usuarioId = (String)abogado.get("idUsuario");
                if (usuarioId != null) {
                    try {
                        Map<String, Object> usuarioResponse = this.securityApiClient.getUsuario(usuarioId);
                        if (usuarioResponse != null && ((Boolean)usuarioResponse.get("success")).booleanValue()) {
                            Map<String, Object> usuario = (Map<String, Object>)usuarioResponse.get("data");
                            String nombre = (String)usuario.get("nombre");
                            String apellido = (String)usuario.get("apellido");
                            if (nombre != null && apellido != null) {
                                return nombre + " " + apellido;
                            }
                            if (nombre != null) {
                                return nombre;
                            }
                        }
                    }
                    catch (Exception usuarioResponse) {
                        // empty catch block
                    }
                }
                if ((nombreAbogado = (String)abogado.get("nombre")) != null) {
                    return nombreAbogado;
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        return "Abogado " + abogadoId;
    }

    private String getEtapaNombre(String idEtapaCaso, String token) {
        try {
            Map<String, Object> etapa;
            String nombreEtapa;
            Map<String, Object> etapaResponse;
            Map<String, Object> etapaTipo;
            String idEtapa;
            Map<String, Object> etapaTipoResponse;
            Map<String, Object> etapaCaso;
            String idEtapaTipoProceso;
            Map<String, Object> etapaCasoResponse = this.backendServicePort.forwardRequest("/etapas-casos/" + idEtapaCaso, "GET", null, token);
            if (((Boolean)etapaCasoResponse.get("success")).booleanValue() && (idEtapaTipoProceso = (String)(etapaCaso = (Map<String, Object>)etapaCasoResponse.get("data")).get("idEtapaTipoProceso")) != null && ((Boolean)(etapaTipoResponse = this.backendServicePort.forwardRequest("/etapas-tipo-proceso/" + idEtapaTipoProceso, "GET", null, token)).get("success")).booleanValue() && (idEtapa = (String)(etapaTipo = (Map<String, Object>)etapaTipoResponse.get("data")).get("idEtapa")) != null && ((Boolean)(etapaResponse = this.backendServicePort.forwardRequest("/etapas/" + idEtapa, "GET", null, token)).get("success")).booleanValue() && (nombreEtapa = (String)(etapa = (Map<String, Object>)etapaResponse.get("data")).get("nombre")) != null) {
                return nombreEtapa;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return "Etapa no identificada";
    }

    private String getEtapaNombreFromValor(String idValorCampoEtapa, String token) {
        try {
            Map<String, Object> etapa;
            String nombreEtapa;
            Map<String, Object> etapaResponse;
            Map<String, Object> etapaTipo;
            String idEtapa;
            Map<String, Object> etapaTipoResponse;
            Map<String, Object> campoEtapa;
            String idEtapaTipoProceso;
            Map<String, Object> campoEtapaResponse;
            Map<String, Object> valor;
            String idCamposEtapa;
            Map<String, Object> valorResponse = this.backendServicePort.forwardRequest("/valores-campos-etapa/" + idValorCampoEtapa, "GET", null, token);
            if (((Boolean)valorResponse.get("success")).booleanValue() && (idCamposEtapa = (String)(valor = (Map<String, Object>)valorResponse.get("data")).get("idCamposEtapa")) != null && ((Boolean)(campoEtapaResponse = this.backendServicePort.forwardRequest("/campos-etapa/" + idCamposEtapa, "GET", null, token)).get("success")).booleanValue() && (idEtapaTipoProceso = (String)(campoEtapa = (Map<String, Object>)campoEtapaResponse.get("data")).get("idEtapaTipoProceso")) != null && ((Boolean)(etapaTipoResponse = this.backendServicePort.forwardRequest("/etapas-tipo-proceso/" + idEtapaTipoProceso, "GET", null, token)).get("success")).booleanValue() && (idEtapa = (String)(etapaTipo = (Map<String, Object>)etapaTipoResponse.get("data")).get("idEtapa")) != null && ((Boolean)(etapaResponse = this.backendServicePort.forwardRequest("/etapas/" + idEtapa, "GET", null, token)).get("success")).booleanValue() && (nombreEtapa = (String)(etapa = (Map<String, Object>)etapaResponse.get("data")).get("nombre")) != null) {
                return nombreEtapa;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return "Etapa no identificada";
    }
}

