/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Service
 */
package com.bancoldex.cobrojuridico.application.usecases;

import com.bancoldex.cobrojuridico.application.dtos.ResumenActualizacionesDTO;
import com.bancoldex.cobrojuridico.application.ports.BackendServicePort;
import com.bancoldex.cobrojuridico.infrastructure.clients.SecurityApiClient;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class GetResumenActualizacionesUseCase {
    private final BackendServicePort backendServicePort;
    private final SecurityApiClient securityApiClient;

    public GetResumenActualizacionesUseCase(BackendServicePort backendServicePort, SecurityApiClient securityApiClient) {
        this.backendServicePort = backendServicePort;
        this.securityApiClient = securityApiClient;
    }

    public ResumenActualizacionesDTO execute(String fechaDesde, String fechaHasta) {
        String appToken = this.securityApiClient.getApplicationToken();
        if (appToken == null) {
            throw new RuntimeException("Error al obtener token de aplicaci\u00f3n");
        }
        ResumenActualizacionesDTO resumen = new ResumenActualizacionesDTO();
        resumen.setFechaConsulta(LocalDateTime.now());
        try {
            Map<String, Object> historicoResponse;
            Object endpoint = "/historico-valores-campos";
            if (fechaDesde != null || fechaHasta != null) {
                endpoint = (String)endpoint + "?";
                if (fechaDesde != null) {
                    endpoint = (String)endpoint + "fechaDesde=" + fechaDesde;
                }
                if (fechaHasta != null) {
                    endpoint = (String)endpoint + (fechaDesde != null ? "&" : "") + "fechaHasta=" + fechaHasta;
                }
            }
            if (((Boolean)(historicoResponse = this.backendServicePort.forwardRequest((String)endpoint, "GET", null, appToken)).get("success")).booleanValue() && historicoResponse.get("data") != null) {
                List<Map<String, Object>> historicos = (List<Map<String, Object>>)historicoResponse.get("data");
                resumen.setCasosActualizados(this.procesarHistoricos(historicos, appToken));
            } else {
                resumen.setCasosActualizados(new ArrayList<ResumenActualizacionesDTO.CasoActualizadoDTO>());
            }
        }
        catch (Exception e) {
            resumen.setCasosActualizados(new ArrayList<ResumenActualizacionesDTO.CasoActualizadoDTO>());
        }
        resumen.setTotalCasosModificados(resumen.getCasosActualizados().size());
        return resumen;
    }

    private List<ResumenActualizacionesDTO.CasoActualizadoDTO> procesarHistoricos(List<Map<String, Object>> historicos, String appToken) {
        HashMap<String, List<Map<String, Object>>> historicosPorCaso = new HashMap<String, List<Map<String, Object>>>();
        for (Map<String, Object> historico : historicos) {
            String idValor = (String)historico.get("idValor");
            try {
                Map<String, Object> valorResponse = this.backendServicePort.forwardRequest("/valores-campos-etapa/" + idValor, "GET", null, appToken);
                if (!((Boolean)valorResponse.get("success")).booleanValue()) continue;
                Map<String, Object> valor = (Map<String, Object>)valorResponse.get("data");
                String idCaso = (String)valor.get("idCaso");
                historicosPorCaso.computeIfAbsent(idCaso, k -> new ArrayList()).add(historico);
            }
            catch (Exception valorResponse) {}
        }
        ArrayList<ResumenActualizacionesDTO.CasoActualizadoDTO> casosActualizados = new ArrayList<ResumenActualizacionesDTO.CasoActualizadoDTO>();
        for (Map.Entry entry : historicosPorCaso.entrySet()) {
            ResumenActualizacionesDTO.CasoActualizadoDTO casoDTO;
            List<Map<String, Object>> historicosCaso;
            block17: {
                String idCaso = (String)entry.getKey();
                historicosCaso = (List<Map<String, Object>>)entry.getValue();
                casoDTO = new ResumenActualizacionesDTO.CasoActualizadoDTO();
                casoDTO.setIdCaso(idCaso);
                try {
                    Map<String, Object> casoResponse = this.backendServicePort.forwardRequest("/casos/" + idCaso, "GET", null, appToken);
                    if (!((Boolean)casoResponse.get("success")).booleanValue()) break block17;
                    Map<String, Object> caso = (Map<String, Object>)casoResponse.get("data");
                    String contraparteId = (String)caso.get("idContraparte");
                    if (contraparteId != null) {
                        try {
                            Map<String, Object> contraparteResponse = this.backendServicePort.forwardRequest("/contrapartes/" + contraparteId, "GET", null, appToken);
                            if (((Boolean)contraparteResponse.get("success")).booleanValue()) {
                                Map<String, Object> contraparte = (Map<String, Object>)contraparteResponse.get("data");
                                String nombre = (String)contraparte.get("razonSocial");
                                if (nombre == null) {
                                    nombre = (String)contraparte.get("nombreCompleto");
                                }
                                casoDTO.setNombreContraparte(nombre != null ? nombre : "No disponible");
                            }
                        }
                        catch (Exception e) {
                            casoDTO.setNombreContraparte("No disponible");
                        }
                    }
                    casoDTO.setNombreAbogado("Abogado Externo");
                }
                catch (Exception e) {
                    casoDTO.setNombreContraparte("No disponible");
                    casoDTO.setNombreAbogado("No disponible");
                }
            }
            HashSet<String> etapasModificadas = new HashSet<String>();
            LocalDateTime fechaUltimaModificacion = null;
            String usuarioModificacion = null;
            for (Map<String, Object> historico : historicosCaso) {
                String idValor = (String)historico.get("idValor");
                try {
                    Map<String, Object> etapaTipo;
                    String idEtapa;
                    Map<String, Object> etapaResponse;
                    Map<String, Object> campoEtapa;
                    String idEtapasTipoProceso;
                    Map<String, Object> etapaTipoResponse;
                    Map<String, Object> valor;
                    String idCampoEtapa;
                    Map<String, Object> campoEtapaResponse;
                    Map<String, Object> valorResponse = this.backendServicePort.forwardRequest("/valores-campos-etapa/" + idValor, "GET", null, appToken);
                    if (((Boolean)valorResponse.get("success")).booleanValue() && ((Boolean)(campoEtapaResponse = this.backendServicePort.forwardRequest("/campos-etapa/" + (idCampoEtapa = (String)(valor = (Map<String, Object>)valorResponse.get("data")).get("idCamposEtapa")), "GET", null, appToken)).get("success")).booleanValue() && ((Boolean)(etapaTipoResponse = this.backendServicePort.forwardRequest("/etapas-tipo-proceso/" + (idEtapasTipoProceso = (String)(campoEtapa = (Map<String, Object>)campoEtapaResponse.get("data")).get("idEtapasTipoProceso")), "GET", null, appToken)).get("success")).booleanValue() && ((Boolean)(etapaResponse = this.backendServicePort.forwardRequest("/etapas/" + (idEtapa = (String)(etapaTipo = (Map<String, Object>)etapaTipoResponse.get("data")).get("idEtapa")), "GET", null, appToken)).get("success")).booleanValue()) {
                        Map<String, Object> etapa = (Map<String, Object>)etapaResponse.get("data");
                        etapasModificadas.add((String)etapa.get("nombreEtapa"));
                    }
                }
                catch (Exception valorResponse) {
                    // empty catch block
                }
                try {
                    String fechaStr = historico.get("fechaCambio").toString();
                    LocalDateTime fecha = LocalDateTime.parse(fechaStr, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
                    if (fechaUltimaModificacion != null && !fecha.isAfter(fechaUltimaModificacion)) continue;
                    fechaUltimaModificacion = fecha;
                    usuarioModificacion = (String)historico.get("usuarioCreacion");
                }
                catch (Exception exception) {}
            }
            casoDTO.setEtapasModificadas(new ArrayList<String>(etapasModificadas));
            casoDTO.setTotalCamposModificados(historicosCaso.size());
            casoDTO.setFechaUltimaModificacion(fechaUltimaModificacion);
            casoDTO.setUsuarioModificacion(usuarioModificacion != null ? usuarioModificacion : "Usuario desconocido");
            casosActualizados.add(casoDTO);
        }
        return casosActualizados.stream().sorted((a, b) -> {
            if (a.getFechaUltimaModificacion() == null) {
                return 1;
            }
            if (b.getFechaUltimaModificacion() == null) {
                return -1;
            }
            return b.getFechaUltimaModificacion().compareTo(a.getFechaUltimaModificacion());
        }).collect(Collectors.toList());
    }
}

