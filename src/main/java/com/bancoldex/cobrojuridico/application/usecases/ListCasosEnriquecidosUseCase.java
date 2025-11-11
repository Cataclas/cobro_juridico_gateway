/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.stereotype.Service
 *  org.springframework.transaction.annotation.Transactional
 */
package com.bancoldex.cobrojuridico.application.usecases;

import com.bancoldex.cobrojuridico.application.dtos.CasoEnriquecidoDTO;
import com.bancoldex.cobrojuridico.application.mappers.CasoEnriquecidoMapper;
import com.bancoldex.cobrojuridico.application.ports.BackendServicePort;
import com.bancoldex.cobrojuridico.infrastructure.clients.SecurityApiClient;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly=true)
public class ListCasosEnriquecidosUseCase {
    private static final Logger logger = LoggerFactory.getLogger(ListCasosEnriquecidosUseCase.class);
    private final BackendServicePort backendServicePort;
    private final SecurityApiClient securityApiClient;
    private final CasoEnriquecidoMapper mapper;

    public ListCasosEnriquecidosUseCase(BackendServicePort backendServicePort, SecurityApiClient securityApiClient, CasoEnriquecidoMapper mapper) {
        this.backendServicePort = backendServicePort;
        this.securityApiClient = securityApiClient;
        this.mapper = mapper;
    }

    public Map<String, Object> execute(int page, int size) {
        logger.info("Listando casos enriquecidos - page: {}, size: {}", (Object)page, (Object)size);
        String applicationToken = this.securityApiClient.getApplicationToken();
        if (applicationToken == null) {
            throw new RuntimeException("Error al obtener token de aplicaci\u00f3n");
        }
        String endpoint = String.format("/api/casos?page=%d&size=%d", page, size);
        Map<String, Object> response = this.backendServicePort.forwardRequest(endpoint, "GET", null, applicationToken);
        if (!((Boolean)response.get("success")).booleanValue()) {
            logger.error("Error al obtener lista de casos: {}", response.get("message"));
            throw new RuntimeException("Error al obtener lista de casos: " + String.valueOf(response.get("message")));
        }
        Map<String, Object> data = (Map<String, Object>)response.get("data");
        List<Map<String, Object>> casos = (List<Map<String, Object>>)data.get("content");
        ArrayList<CasoEnriquecidoDTO> casosEnriquecidos = new ArrayList<CasoEnriquecidoDTO>();
        for (Map<String, Object> caso : casos) {
            Map<String, Object> casoConDatos = this.enriquecerCaso(caso, applicationToken);
            CasoEnriquecidoDTO casoDTO = this.mapper.mapToCasoEnriquecido(casoConDatos);
            if (casoDTO == null) continue;
            casosEnriquecidos.add(casoDTO);
        }
        HashMap<String, ArrayList<CasoEnriquecidoDTO>> pageResult = new HashMap<String, ArrayList<CasoEnriquecidoDTO>>();
        pageResult.put("content", casosEnriquecidos);
        pageResult.put("pageable", (ArrayList<CasoEnriquecidoDTO>)data.get("pageable"));
        pageResult.put("totalElements", (ArrayList<CasoEnriquecidoDTO>)data.get("totalElements"));
        pageResult.put("totalPages", (ArrayList<CasoEnriquecidoDTO>)data.get("totalPages"));
        pageResult.put("size", (ArrayList<CasoEnriquecidoDTO>)data.get("size"));
        pageResult.put("number", (ArrayList<CasoEnriquecidoDTO>)data.get("number"));
        pageResult.put("first", (ArrayList<CasoEnriquecidoDTO>)data.get("first"));
        pageResult.put("last", (ArrayList<CasoEnriquecidoDTO>)data.get("last"));
        pageResult.put("numberOfElements", (ArrayList<CasoEnriquecidoDTO>)data.get("numberOfElements"));
        pageResult.put("empty", (ArrayList<CasoEnriquecidoDTO>)data.get("empty"));
        response.put("data", pageResult);
        logger.info("Lista de casos enriquecidos obtenida exitosamente");
        return response;
    }

    private Map<String, Object> enriquecerCaso(Map<String, Object> caso, String token) {
        String idCaso = (String)caso.get("idCaso");
        String idContraparte = (String)caso.get("idContraparte");
        String idAbogadoExterno = (String)caso.get("idAbogadoExterno");
        String idFNG = (String)caso.get("idFNG");
        CompletableFuture<Map<String, Object>> contraparteFuture = CompletableFuture.supplyAsync(() -> this.obtenerContraparte(idContraparte, token));
        CompletableFuture<Map<String, Object>> abogadoFuture = CompletableFuture.supplyAsync(() -> this.obtenerAbogadoExterno(idAbogadoExterno, token));
        CompletableFuture<List<Map<String, Object>>> avalistasFuture = CompletableFuture.supplyAsync(() -> this.obtenerAvalistas(idCaso, token));
        CompletableFuture<List<Map<String, Object>>> contratosFuture = CompletableFuture.supplyAsync(() -> this.obtenerContratos(idCaso, token));
        CompletableFuture<Map<String, Object>> fngFuture = CompletableFuture.supplyAsync(() -> idFNG != null ? this.obtenerFNG(idFNG, token) : null);
        try {
            CompletableFuture.allOf(contraparteFuture, abogadoFuture, avalistasFuture, contratosFuture, fngFuture).join();
            caso.put("contraparte", contraparteFuture.get());
            caso.put("abogadoExterno", abogadoFuture.get());
            caso.put("avalistas", avalistasFuture.get());
            caso.put("contratos", contratosFuture.get());
            if (idFNG != null) {
                caso.put("fng", fngFuture.get());
            }
        }
        catch (Exception e) {
            logger.warn("Error al enriquecer caso {}: {}", (Object)idCaso, (Object)e.getMessage());
        }
        return caso;
    }

    private Map<String, Object> obtenerContraparte(String idContraparte, String token) {
        try {
            Map<String, Object> response = this.backendServicePort.forwardRequest("/api/contrapartes/" + idContraparte, "GET", null, token);
            if (response != null && Boolean.TRUE.equals(response.get("success"))) {
                return (Map<String, Object>)response.get("data");
            }
            return null;
        }
        catch (Exception e) {
            logger.debug("Error al obtener contraparte {}: {}", (Object)idContraparte, (Object)e.getMessage());
            return null;
        }
    }

    private Map<String, Object> obtenerAbogadoExterno(String idAbogado, String token) {
        try {
            logger.info("Buscando abogado externo con ID: {}", (Object)idAbogado);
            Map<String, Object> response = this.backendServicePort.forwardRequest("/api/abogados-externos/" + idAbogado, "GET", null, token);
            logger.info("Respuesta abogado externo completa: {}", response);
            if (response != null && response.containsKey("idAbogadoExterno")) {
                logger.info("Datos abogado externo obtenidos directamente: {}", response);
                return response;
            }
            if (response != null && response.get("data") != null) {
                Map<String, Object> data = (Map<String, Object>)response.get("data");
                logger.info("Datos abogado externo obtenidos desde data: {}", (Object)data);
                return data;
            }
            logger.warn("No se encontr\u00f3 abogado externo con ID: {} o respuesta inv\u00e1lida", (Object)idAbogado);
            return null;
        }
        catch (Exception e) {
            logger.error("Error al obtener abogado externo {}: {}", new Object[]{idAbogado, e.getMessage(), e});
            return null;
        }
    }

    private List<Map<String, Object>> obtenerAvalistas(String idCaso, String token) {
        try {
            Map<String, Object> response = this.backendServicePort.forwardRequest("/api/avalistas-caso/caso/" + idCaso, "GET", null, token);
            if (response != null && Boolean.TRUE.equals(response.get("success")) && response.get("data") != null) {
                List<Map<String, Object>> avalistaCasos = (List<Map<String, Object>>)response.get("data");
                ArrayList<Map<String, Object>> avalistas = new ArrayList<Map<String, Object>>();
                for (Map<String, Object> avalistaCaso : avalistaCasos) {
                    String idAvalista = (String)avalistaCaso.get("idAvalista");
                    Map<String, Object> avalista = this.obtenerAvalista(idAvalista, token);
                    if (avalista == null) continue;
                    avalista.put("porcentajeAval", avalistaCaso.get("porcentajeAval"));
                    avalistas.add(avalista);
                }
                return avalistas;
            }
        }
        catch (Exception e) {
            logger.debug("Error al obtener avalistas para caso {}: {}", (Object)idCaso, (Object)e.getMessage());
        }
        return new ArrayList<Map<String, Object>>();
    }

    private Map<String, Object> obtenerAvalista(String idAvalista, String token) {
        try {
            Map<String, Object> response = this.backendServicePort.forwardRequest("/api/avalistas/" + idAvalista, "GET", null, token);
            if (response != null && Boolean.TRUE.equals(response.get("success"))) {
                return (Map<String, Object>)response.get("data");
            }
            return null;
        }
        catch (Exception e) {
            logger.debug("Error al obtener avalista {}: {}", (Object)idAvalista, (Object)e.getMessage());
            return null;
        }
    }

    private List<Map<String, Object>> obtenerContratos(String idCaso, String token) {
        try {
            Map<String, Object> response = this.backendServicePort.forwardRequest("/api/contratos-caso/caso/" + idCaso, "GET", null, token);
            if (response != null && Boolean.TRUE.equals(response.get("success")) && response.get("data") != null) {
                List<Map<String, Object>> contratoCasos = (List<Map<String, Object>>)response.get("data");
                ArrayList<Map<String, Object>> contratos = new ArrayList<Map<String, Object>>();
                for (Map<String, Object> contratoCaso : contratoCasos) {
                    String idContrato = (String)contratoCaso.get("idContrato");
                    Map<String, Object> contrato = this.obtenerContrato(idContrato, token);
                    if (contrato == null) continue;
                    contratos.add(contrato);
                }
                return contratos;
            }
        }
        catch (Exception e) {
            logger.debug("Error al obtener contratos para caso {}: {}", (Object)idCaso, (Object)e.getMessage());
        }
        return new ArrayList<Map<String, Object>>();
    }

    private Map<String, Object> obtenerContrato(String idContrato, String token) {
        try {
            Map<String, Object> response = this.backendServicePort.forwardRequest("/api/contratos/" + idContrato, "GET", null, token);
            if (response != null && Boolean.TRUE.equals(response.get("success"))) {
                return (Map<String, Object>)response.get("data");
            }
            return null;
        }
        catch (Exception e) {
            logger.debug("Error al obtener contrato {}: {}", (Object)idContrato, (Object)e.getMessage());
            return null;
        }
    }

    private Map<String, Object> obtenerFNG(String idFNG, String token) {
        try {
            Map<String, Object> response = this.backendServicePort.forwardRequest("/api/fng/" + idFNG, "GET", null, token);
            if (response != null && Boolean.TRUE.equals(response.get("success"))) {
                return (Map<String, Object>)response.get("data");
            }
            return null;
        }
        catch (Exception e) {
            logger.debug("Error al obtener FNG {}: {}", (Object)idFNG, (Object)e.getMessage());
            return null;
        }
    }
}

