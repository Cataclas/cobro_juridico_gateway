package com.bancoldex.cobrojuridico.application.usecases;

import com.bancoldex.cobrojuridico.application.dtos.CasoEnriquecidoDTO;
import com.bancoldex.cobrojuridico.application.mappers.CasoEnriquecidoMapper;
import com.bancoldex.cobrojuridico.application.ports.BackendServicePort;
import com.bancoldex.cobrojuridico.infrastructure.clients.SecurityApiClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Caso de uso para listar casos enriquecidos con datos relacionados.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
@Transactional(readOnly = true)
public class ListCasosEnriquecidosUseCase {

    private static final Logger logger = LoggerFactory.getLogger(ListCasosEnriquecidosUseCase.class);
    
    private final BackendServicePort backendServicePort;
    private final SecurityApiClient securityApiClient;
    private final CasoEnriquecidoMapper mapper;

    public ListCasosEnriquecidosUseCase(BackendServicePort backendServicePort, 
                                      SecurityApiClient securityApiClient,
                                      CasoEnriquecidoMapper mapper) {
        this.backendServicePort = backendServicePort;
        this.securityApiClient = securityApiClient;
        this.mapper = mapper;
    }

    public Map<String, Object> execute(int page, int size) {
        logger.info("Listando casos enriquecidos - page: {}, size: {}", page, size);
        
        String applicationToken = securityApiClient.getApplicationToken();
        if (applicationToken == null) {
            throw new RuntimeException("Error al obtener token de aplicación");
        }

        // Obtener casos base
        String endpoint = String.format("/api/casos?page=%d&size=%d", page, size);
        Map<String, Object> response = backendServicePort.forwardRequest(endpoint, "GET", null, applicationToken);
        
        if (!(Boolean) response.get("success")) {
            logger.error("Error al obtener lista de casos: {}", response.get("message"));
            throw new RuntimeException("Error al obtener lista de casos: " + response.get("message"));
        }

        // Enriquecer cada caso con datos relacionados
        Map<String, Object> data = (Map<String, Object>) response.get("data");
        List<Map<String, Object>> casos = (List<Map<String, Object>>) data.get("content");
        
        List<CasoEnriquecidoDTO> casosEnriquecidos = new ArrayList<>();
        
        for (Map<String, Object> caso : casos) {
            Map<String, Object> casoConDatos = enriquecerCaso(caso, applicationToken);
            CasoEnriquecidoDTO casoDTO = mapper.mapToCasoEnriquecido(casoConDatos);
            if (casoDTO != null) {
                casosEnriquecidos.add(casoDTO);
            }
        }
        
        // Crear estructura de respuesta con DTOs tipados
        Map<String, Object> pageResult = new HashMap<>();
        pageResult.put("content", casosEnriquecidos);
        pageResult.put("pageable", data.get("pageable"));
        pageResult.put("totalElements", data.get("totalElements"));
        pageResult.put("totalPages", data.get("totalPages"));
        pageResult.put("size", data.get("size"));
        pageResult.put("number", data.get("number"));
        pageResult.put("first", data.get("first"));
        pageResult.put("last", data.get("last"));
        pageResult.put("numberOfElements", data.get("numberOfElements"));
        pageResult.put("empty", data.get("empty"));
        
        // Reemplazar data con estructura tipada
        response.put("data", pageResult);
        
        logger.info("Lista de casos enriquecidos obtenida exitosamente");
        return response;
    }

    private Map<String, Object> enriquecerCaso(Map<String, Object> caso, String token) {
        String idCaso = (String) caso.get("idCaso");
        String idContraparte = (String) caso.get("idContraparte");
        String idAbogadoExterno = (String) caso.get("idAbogadoExterno");
        String idFNG = (String) caso.get("idFNG");

        // Obtener datos relacionados en paralelo
        CompletableFuture<Map<String, Object>> contraparteFuture = 
            CompletableFuture.supplyAsync(() -> obtenerContraparte(idContraparte, token));
        
        CompletableFuture<Map<String, Object>> abogadoFuture = 
            CompletableFuture.supplyAsync(() -> obtenerAbogadoExterno(idAbogadoExterno, token));
        
        CompletableFuture<List<Map<String, Object>>> avalistasFuture = 
            CompletableFuture.supplyAsync(() -> obtenerAvalistas(idCaso, token));
        
        CompletableFuture<List<Map<String, Object>>> contratosFuture = 
            CompletableFuture.supplyAsync(() -> obtenerContratos(idCaso, token));
        
        CompletableFuture<Map<String, Object>> fngFuture = 
            CompletableFuture.supplyAsync(() -> idFNG != null ? obtenerFNG(idFNG, token) : null);

        try {
            // Esperar a que todas las llamadas terminen
            CompletableFuture.allOf(contraparteFuture, abogadoFuture, avalistasFuture, contratosFuture, fngFuture).join();

            // Agregar datos enriquecidos al caso
            caso.put("contraparte", contraparteFuture.get());
            caso.put("abogadoExterno", abogadoFuture.get());
            caso.put("avalistas", avalistasFuture.get());
            caso.put("contratos", contratosFuture.get());
            if (idFNG != null) {
                caso.put("fng", fngFuture.get());
            }

        } catch (Exception e) {
            logger.warn("Error al enriquecer caso {}: {}", idCaso, e.getMessage());
        }

        return caso;
    }

    private Map<String, Object> obtenerContraparte(String idContraparte, String token) {
        try {
            Map<String, Object> response = backendServicePort.forwardRequest("/api/contrapartes/" + idContraparte, "GET", null, token);
            if (response != null && Boolean.TRUE.equals(response.get("success"))) {
                return (Map<String, Object>) response.get("data");
            }
            return null;
        } catch (Exception e) {
            logger.debug("Error al obtener contraparte {}: {}", idContraparte, e.getMessage());
            return null;
        }
    }

    private Map<String, Object> obtenerAbogadoExterno(String idAbogado, String token) {
        try {
            logger.info("Buscando abogado externo con ID: {}", idAbogado);
            // Intentar diferentes rutas posibles
            Map<String, Object> response = backendServicePort.forwardRequest("/api/abogados-externos/" + idAbogado, "GET", null, token);
            
            logger.info("Respuesta abogado externo completa: {}", response);
            
            // Si la respuesta directamente contiene los datos del abogado (sin wrapper)
            if (response != null && response.containsKey("idAbogadoExterno")) {
                logger.info("Datos abogado externo obtenidos directamente: {}", response);
                return response;
            }
            
            // Si la respuesta tiene estructura con 'data'
            if (response != null && response.get("data") != null) {
                Map<String, Object> data = (Map<String, Object>) response.get("data");
                logger.info("Datos abogado externo obtenidos desde data: {}", data);
                return data;
            }
            logger.warn("No se encontró abogado externo con ID: {} o respuesta inválida", idAbogado);
            return null;
        } catch (Exception e) {
            logger.error("Error al obtener abogado externo {}: {}", idAbogado, e.getMessage(), e);
            return null;
        }
    }

    private List<Map<String, Object>> obtenerAvalistas(String idCaso, String token) {
        try {
            Map<String, Object> response = backendServicePort.forwardRequest("/api/avalistas-caso/caso/" + idCaso, "GET", null, token);
            if (response != null && Boolean.TRUE.equals(response.get("success")) && response.get("data") != null) {
                List<Map<String, Object>> avalistaCasos = (List<Map<String, Object>>) response.get("data");
                List<Map<String, Object>> avalistas = new ArrayList<>();
                
                for (Map<String, Object> avalistaCaso : avalistaCasos) {
                    String idAvalista = (String) avalistaCaso.get("idAvalista");
                    Map<String, Object> avalista = obtenerAvalista(idAvalista, token);
                    if (avalista != null) {
                        avalista.put("porcentajeAval", avalistaCaso.get("porcentajeAval"));
                        avalistas.add(avalista);
                    }
                }
                return avalistas;
            }
        } catch (Exception e) {
            logger.debug("Error al obtener avalistas para caso {}: {}", idCaso, e.getMessage());
        }
        return new ArrayList<>();
    }

    private Map<String, Object> obtenerAvalista(String idAvalista, String token) {
        try {
            Map<String, Object> response = backendServicePort.forwardRequest("/api/avalistas/" + idAvalista, "GET", null, token);
            if (response != null && Boolean.TRUE.equals(response.get("success"))) {
                return (Map<String, Object>) response.get("data");
            }
            return null;
        } catch (Exception e) {
            logger.debug("Error al obtener avalista {}: {}", idAvalista, e.getMessage());
            return null;
        }
    }

    private List<Map<String, Object>> obtenerContratos(String idCaso, String token) {
        try {
            Map<String, Object> response = backendServicePort.forwardRequest("/api/contratos-caso/caso/" + idCaso, "GET", null, token);
            if (response != null && Boolean.TRUE.equals(response.get("success")) && response.get("data") != null) {
                List<Map<String, Object>> contratoCasos = (List<Map<String, Object>>) response.get("data");
                List<Map<String, Object>> contratos = new ArrayList<>();
                
                for (Map<String, Object> contratoCaso : contratoCasos) {
                    String idContrato = (String) contratoCaso.get("idContrato");
                    Map<String, Object> contrato = obtenerContrato(idContrato, token);
                    if (contrato != null) {
                        contratos.add(contrato);
                    }
                }
                return contratos;
            }
        } catch (Exception e) {
            logger.debug("Error al obtener contratos para caso {}: {}", idCaso, e.getMessage());
        }
        return new ArrayList<>();
    }

    private Map<String, Object> obtenerContrato(String idContrato, String token) {
        try {
            Map<String, Object> response = backendServicePort.forwardRequest("/api/contratos/" + idContrato, "GET", null, token);
            if (response != null && Boolean.TRUE.equals(response.get("success"))) {
                return (Map<String, Object>) response.get("data");
            }
            return null;
        } catch (Exception e) {
            logger.debug("Error al obtener contrato {}: {}", idContrato, e.getMessage());
            return null;
        }
    }

    private Map<String, Object> obtenerFNG(String idFNG, String token) {
        try {
            Map<String, Object> response = backendServicePort.forwardRequest("/api/fng/" + idFNG, "GET", null, token);
            if (response != null && Boolean.TRUE.equals(response.get("success"))) {
                return (Map<String, Object>) response.get("data");
            }
            return null;
        } catch (Exception e) {
            logger.debug("Error al obtener FNG {}: {}", idFNG, e.getMessage());
            return null;
        }
    }
}