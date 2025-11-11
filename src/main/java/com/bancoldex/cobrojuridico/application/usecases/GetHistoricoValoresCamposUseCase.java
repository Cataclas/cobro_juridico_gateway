/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Service
 */
package com.bancoldex.cobrojuridico.application.usecases;

import com.bancoldex.cobrojuridico.application.dtos.HistoricoValoresCamposDTO;
import com.bancoldex.cobrojuridico.application.ports.BackendServicePort;
import com.bancoldex.cobrojuridico.infrastructure.clients.SecurityApiClient;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class GetHistoricoValoresCamposUseCase {
    private final BackendServicePort backendServicePort;
    private final SecurityApiClient securityApiClient;

    public GetHistoricoValoresCamposUseCase(BackendServicePort backendServicePort, SecurityApiClient securityApiClient) {
        this.backendServicePort = backendServicePort;
        this.securityApiClient = securityApiClient;
    }

    public HistoricoValoresCamposDTO execute(String casoId) {
        String abogadoId;
        String appToken = this.securityApiClient.getApplicationToken();
        if (appToken == null) {
            throw new RuntimeException("Error al obtener token de aplicaci\u00f3n");
        }
        Map<String, Object> casoResponse = this.backendServicePort.forwardRequest("/casos/" + casoId, "GET", null, appToken);
        if (!((Boolean)casoResponse.get("success")).booleanValue()) {
            throw new RuntimeException("Caso no encontrado");
        }
        Map casoData = (Map)casoResponse.get("data");
        HistoricoValoresCamposDTO resultado = new HistoricoValoresCamposDTO();
        resultado.setIdCaso(casoId);
        String contraparteId = (String)casoData.get("idContraparte");
        if (contraparteId != null) {
            try {
                Map<String, Object> contraparteResponse = this.backendServicePort.forwardRequest("/contrapartes/" + contraparteId, "GET", null, appToken);
                if (((Boolean)contraparteResponse.get("success")).booleanValue()) {
                    Map<String, Object> contraparte = (Map<String, Object>)contraparteResponse.get("data");
                    String nombre = (String)contraparte.get("razonSocial");
                    if (nombre == null) {
                        nombre = (String)contraparte.get("nombreCompleto");
                    }
                    resultado.setNombreContraparte(nombre != null ? nombre : "No disponible");
                }
            }
            catch (Exception e) {
                resultado.setNombreContraparte("No disponible");
            }
        }
        if ((abogadoId = (String)casoData.get("idAbogadoExterno")) != null) {
            try {
                Map<String, Object> abogadoResponse = this.backendServicePort.forwardRequest("/abogados-externos/" + abogadoId, "GET", null, appToken);
                if (((Boolean)abogadoResponse.get("success")).booleanValue()) {
                    Map<String, Object> abogado = (Map<String, Object>)abogadoResponse.get("data");
                    resultado.setNombreAbogado("Abogado Externo");
                }
            }
            catch (Exception e) {
                resultado.setNombreAbogado("No disponible");
            }
        }
        try {
            Map<String, Object> historicoResponse = this.backendServicePort.forwardRequest("/historico-valores-campos/caso/" + casoId, "GET", null, appToken);
            if (((Boolean)historicoResponse.get("success")).booleanValue() && historicoResponse.get("data") != null) {
                List<Map<String, Object>> historicos = (List<Map<String, Object>>)historicoResponse.get("data");
                resultado.setEtapasModificadas(this.procesarHistorico(historicos, appToken));
            } else {
                resultado.setEtapasModificadas(new ArrayList<HistoricoValoresCamposDTO.EtapaModificadaDTO>());
            }
        }
        catch (Exception e) {
            resultado.setEtapasModificadas(new ArrayList<HistoricoValoresCamposDTO.EtapaModificadaDTO>());
        }
        return resultado;
    }

    private List<HistoricoValoresCamposDTO.EtapaModificadaDTO> procesarHistorico(List<Map<String, Object>> historicos, String appToken) {
        HashMap<String, List<Map<String, Object>>> historicosPorEtapa = new HashMap<String, List<Map<String, Object>>>();
        for (Map<String, Object> historico : historicos) {
            String idValor = (String)historico.get("idValor");
            try {
                Map<String, Object> valor;
                String idCampoEtapa;
                Map<String, Object> campoEtapaResponse;
                Map<String, Object> valorResponse = this.backendServicePort.forwardRequest("/valores-campos-etapa/" + idValor, "GET", null, appToken);
                if (!((Boolean)valorResponse.get("success")).booleanValue() || !((Boolean)(campoEtapaResponse = this.backendServicePort.forwardRequest("/campos-etapa/" + (idCampoEtapa = (String)(valor = (Map<String, Object>)valorResponse.get("data")).get("idCamposEtapa")), "GET", null, appToken)).get("success")).booleanValue()) continue;
                Map<String, Object> campoEtapa = (Map<String, Object>)campoEtapaResponse.get("data");
                String idEtapasTipoProceso = (String)campoEtapa.get("idEtapasTipoProceso");
                historicosPorEtapa.computeIfAbsent(idEtapasTipoProceso, k -> new ArrayList()).add(historico);
            }
            catch (Exception valorResponse) {}
        }
        ArrayList<HistoricoValoresCamposDTO.EtapaModificadaDTO> etapasModificadas = new ArrayList<HistoricoValoresCamposDTO.EtapaModificadaDTO>();
        for (Map.Entry entry : historicosPorEtapa.entrySet()) {
            String idEtapasTipoProceso = (String)entry.getKey();
            List<Map<String, Object>> historicosEtapa = (List<Map<String, Object>>)entry.getValue();
            HistoricoValoresCamposDTO.EtapaModificadaDTO etapaDTO = new HistoricoValoresCamposDTO.EtapaModificadaDTO();
            etapaDTO.setIdEtapa(idEtapasTipoProceso);
            try {
                Map<String, Object> etapaTipo;
                String idEtapa;
                Map<String, Object> etapaResponse;
                Map<String, Object> etapaTipoResponse = this.backendServicePort.forwardRequest("/etapas-tipo-proceso/" + idEtapasTipoProceso, "GET", null, appToken);
                if (((Boolean)etapaTipoResponse.get("success")).booleanValue() && ((Boolean)(etapaResponse = this.backendServicePort.forwardRequest("/etapas/" + (idEtapa = (String)(etapaTipo = (Map<String, Object>)etapaTipoResponse.get("data")).get("idEtapa")), "GET", null, appToken)).get("success")).booleanValue()) {
                    Map<String, Object> etapa = (Map<String, Object>)etapaResponse.get("data");
                    etapaDTO.setNombreEtapa((String)etapa.get("nombreEtapa"));
                }
            }
            catch (Exception e) {
                etapaDTO.setNombreEtapa("Etapa desconocida");
            }
            ArrayList<HistoricoValoresCamposDTO.CampoModificadoDTO> camposModificados = new ArrayList<HistoricoValoresCamposDTO.CampoModificadoDTO>();
            LocalDateTime fechaUltimaModificacion = null;
            String usuarioModificacion = null;
            for (Map<String, Object> historico : historicosEtapa) {
                HistoricoValoresCamposDTO.CampoModificadoDTO campoDTO = new HistoricoValoresCamposDTO.CampoModificadoDTO();
                String idValor = (String)historico.get("idValor");
                try {
                    Map<String, Object> campoEtapa;
                    String idCampo;
                    Map<String, Object> campoResponse;
                    Map<String, Object> valor;
                    String idCampoEtapa;
                    Map<String, Object> campoEtapaResponse;
                    Map<String, Object> valorResponse = this.backendServicePort.forwardRequest("/valores-campos-etapa/" + idValor, "GET", null, appToken);
                    if (((Boolean)valorResponse.get("success")).booleanValue() && ((Boolean)(campoEtapaResponse = this.backendServicePort.forwardRequest("/campos-etapa/" + (idCampoEtapa = (String)(valor = (Map<String, Object>)valorResponse.get("data")).get("idCamposEtapa")), "GET", null, appToken)).get("success")).booleanValue() && ((Boolean)(campoResponse = this.backendServicePort.forwardRequest("/campos/" + (idCampo = (String)(campoEtapa = (Map<String, Object>)campoEtapaResponse.get("data")).get("idCampo")), "GET", null, appToken)).get("success")).booleanValue()) {
                        Map<String, Object> campo = (Map<String, Object>)campoResponse.get("data");
                        campoDTO.setNombreCampo((String)campo.get("nombreCampo"));
                    }
                }
                catch (Exception e) {
                    campoDTO.setNombreCampo("Campo desconocido");
                }
                campoDTO.setValorAnterior((String)historico.get("valorAnterior"));
                campoDTO.setValorNuevo((String)historico.get("valorNuevo"));
                try {
                    String fechaStr = historico.get("fechaCambio").toString();
                    LocalDateTime fecha = LocalDateTime.parse(fechaStr, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
                    campoDTO.setFechaCambio(fecha);
                    if (fechaUltimaModificacion == null || fecha.isAfter(fechaUltimaModificacion)) {
                        fechaUltimaModificacion = fecha;
                        usuarioModificacion = (String)historico.get("usuarioCreacion");
                    }
                }
                catch (Exception e) {
                    campoDTO.setFechaCambio(LocalDateTime.now());
                }
                camposModificados.add(campoDTO);
            }
            etapaDTO.setCamposModificados(camposModificados);
            etapaDTO.setTotalCamposModificados(camposModificados.size());
            etapaDTO.setFechaUltimaModificacion(fechaUltimaModificacion);
            etapaDTO.setUsuarioModificacion(usuarioModificacion != null ? usuarioModificacion : "Usuario desconocido");
            etapasModificadas.add(etapaDTO);
        }
        return etapasModificadas.stream().sorted((a, b) -> {
            if (a.getFechaUltimaModificacion() == null) {
                return 1;
            }
            if (b.getFechaUltimaModificacion() == null) {
                return -1;
            }
            return b.getFechaUltimaModificacion().compareTo(a.getFechaUltimaModificacion());
        }).collect(Collectors.toList());
    }

    public String generarMensajeNotificacion(HistoricoValoresCamposDTO historico) {
        if (historico.getEtapasModificadas().isEmpty()) {
            return null;
        }
        StringBuilder mensaje = new StringBuilder();
        mensaje.append("El caso asociado a la contraparte ").append(historico.getNombreContraparte()).append(", ha sido modificado por el abogado ").append(historico.getNombreAbogado()).append(", en la(s) etapa(s): ");
        List etapas = historico.getEtapasModificadas().stream().map(HistoricoValoresCamposDTO.EtapaModificadaDTO::getNombreEtapa).collect(Collectors.toList());
        mensaje.append(String.join((CharSequence)", ", etapas)).append(".");
        return mensaje.toString();
    }
}

