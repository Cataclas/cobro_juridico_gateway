/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.v3.oas.annotations.Operation
 *  io.swagger.v3.oas.annotations.media.Content
 *  io.swagger.v3.oas.annotations.media.ExampleObject
 *  io.swagger.v3.oas.annotations.responses.ApiResponse
 *  io.swagger.v3.oas.annotations.tags.Tag
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.http.ResponseEntity
 *  org.springframework.web.bind.annotation.CookieValue
 *  org.springframework.web.bind.annotation.CrossOrigin
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RestController
 *  org.springframework.web.reactive.function.client.WebClient$Builder
 */
package com.bancoldex.cobrojuridico.infrastructure.controllers;

import com.bancoldex.cobrojuridico.application.dtos.ApiResponseDTO;
import com.bancoldex.cobrojuridico.infrastructure.clients.SecurityApiClient;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

@RestController
@RequestMapping(value={"/catalog"})
@Tag(name="Cat\u00e1logos", description="Listas desplegables para formularios")
@CrossOrigin(origins={"http://localhost:4200"}, allowCredentials="true")
public class CatalogController {
    @Value(value="${services.backend.url}")
    private String backendServiceUrl;
    @Value(value="${services.parameter.url}")
    private String parameterServiceUrl;
    private final WebClient.Builder webClientBuilder;
    private final SecurityApiClient securityApiClient;

    public CatalogController(WebClient.Builder webClientBuilder, SecurityApiClient securityApiClient) {
        this.webClientBuilder = webClientBuilder;
        this.securityApiClient = securityApiClient;
    }

    @GetMapping(value={"/acciones"})
    @Operation(summary="Listar acciones legales", description="Obtiene la lista de acciones legales disponibles", responses={@ApiResponse(responseCode="200", description="Lista de acciones obtenida exitosamente", content={@Content(mediaType="application/json", examples={@ExampleObject(value="{\"success\": true, \"data\": [{\"idAccion\": \"123\", \"nombreAccion\": \"COBRO EJECUTIVO\"}]}")})})})
    public ResponseEntity<ApiResponseDTO> getAcciones(@CookieValue(value="auth_token", required=false) String userToken) {
        try {
            String appToken = this.securityApiClient.getApplicationToken();
            Object result = this.webClientBuilder.build().get().uri(this.backendServiceUrl + "/acciones", new Object[0]).headers(headers -> headers.set("Authorization", "Bearer " + appToken)).retrieve().bodyToMono(Object.class).block();
            Object simplifiedData = this.extractDropdownData(result, "content");
            return ResponseEntity.ok(new ApiResponseDTO<Object>(true, simplifiedData, "Acciones obtenidas exitosamente"));
        }
        catch (Exception e) {
            return ResponseEntity.status((int)500).body(new ApiResponseDTO(false, e.getMessage()));
        }
    }

    @GetMapping(value={"/tipos-proceso"})
    @Operation(summary="Listar tipos de proceso", description="Obtiene la lista de tipos de proceso disponibles", responses={@ApiResponse(responseCode="200", description="Lista de tipos de proceso obtenida exitosamente", content={@Content(mediaType="application/json", examples={@ExampleObject(value="{\"success\": true, \"data\": [{\"idTipoProceso\": \"456\", \"nombreTipoProceso\": \"A_FAVOR_EJECUTIVO\"}]}")})})})
    public ResponseEntity<ApiResponseDTO> getTiposProceso(@CookieValue(value="auth_token", required=false) String userToken) {
        try {
            String appToken = this.securityApiClient.getApplicationToken();
            Object result = this.webClientBuilder.build().get().uri(this.backendServiceUrl + "/tipos-proceso", new Object[0]).headers(headers -> headers.set("Authorization", "Bearer " + appToken)).retrieve().bodyToMono(Object.class).block();
            Object simplifiedData = this.extractDropdownData(result, "content");
            return ResponseEntity.ok(new ApiResponseDTO<Object>(true, simplifiedData, "Tipos de proceso obtenidos exitosamente"));
        }
        catch (Exception e) {
            return ResponseEntity.status((int)500).body(new ApiResponseDTO(false, e.getMessage()));
        }
    }

    @GetMapping(value={"/juzgados"})
    @Operation(summary="Listar juzgados", description="Obtiene la lista de juzgados activos disponibles", responses={@ApiResponse(responseCode="200", description="Lista de juzgados obtenida exitosamente", content={@Content(mediaType="application/json", examples={@ExampleObject(value="{\"success\": true, \"data\": [{\"idJuzgado\": \"123\", \"nombreJuzgado\": \"Juzgado Civil del Circuito\"}]}")})})})
    public ResponseEntity<ApiResponseDTO> getJuzgados(@CookieValue(value="auth_token", required=false) String userToken) {
        try {
            String appToken = this.securityApiClient.getApplicationToken();
            Object result = this.webClientBuilder.build().get().uri(this.backendServiceUrl + "/juzgados/activos", new Object[0]).headers(headers -> headers.set("Authorization", "Bearer " + appToken)).retrieve().bodyToMono(Object.class).block();
            Object simplifiedData = this.extractDropdownData(result, "data");
            return ResponseEntity.ok(new ApiResponseDTO<Object>(true, simplifiedData, "Juzgados obtenidos exitosamente"));
        }
        catch (Exception e) {
            return ResponseEntity.status((int)500).body(new ApiResponseDTO(false, e.getMessage()));
        }
    }

    @GetMapping(value={"/abogados-externos"})
    @Operation(summary="Listar abogados externos", description="Obtiene la lista de abogados externos disponibles", responses={@ApiResponse(responseCode="200", description="Lista de abogados externos obtenida exitosamente", content={@Content(mediaType="application/json", examples={@ExampleObject(value="{\"success\": true, \"data\": [{\"idAbogadoExterno\": \"789\", \"nombres\": \"Juan\", \"apellidos\": \"P\u00e9rez\"}]}")})})})
    public ResponseEntity<ApiResponseDTO> getAbogadosExternos(@CookieValue(value="auth_token", required=false) String userToken) {
        try {
            String appToken = this.securityApiClient.getApplicationToken();
            Object result = this.webClientBuilder.build().get().uri(this.backendServiceUrl + "/abogados-externos/paginado?page=0&size=100", new Object[0]).headers(headers -> headers.set("Authorization", "Bearer " + appToken)).retrieve().bodyToMono(Object.class).block();
            System.out.println("Backend response: " + String.valueOf(result));
            List contentArray = null;
            if (result instanceof Map) {
                Map resultMap = (Map)result;
                System.out.println("Result map keys: " + String.valueOf(resultMap.keySet()));
                Object data = resultMap.get("data");
                System.out.println("Data object: " + String.valueOf(data));
                if (data instanceof Map) {
                    Map dataMap = (Map)data;
                    System.out.println("Data map keys: " + String.valueOf(dataMap.keySet()));
                    contentArray = (List)dataMap.get("content");
                    System.out.println("Content array size: " + String.valueOf(contentArray != null ? Integer.valueOf(contentArray.size()) : "null"));
                }
            }
            if (contentArray == null) {
                Map extractedMap;
                Object extracted = this.extractDropdownData(result, "content");
                System.out.println("Extracted object type: " + (extracted != null ? extracted.getClass().getSimpleName() : "null"));
                if (extracted instanceof List) {
                    contentArray = (List)extracted;
                } else if (extracted instanceof Map && (extractedMap = (Map)extracted).containsKey("content")) {
                    contentArray = (List)extractedMap.get("content");
                }
                System.out.println("Final content array size: " + String.valueOf(contentArray != null ? Integer.valueOf(contentArray.size()) : "null"));
            }
            if (contentArray == null || contentArray.isEmpty()) {
                return ResponseEntity.ok(new ApiResponseDTO(true, List.of(), "No se encontraron abogados externos"));
            }
            Object enrichedData = this.enrichWithCityNames(contentArray, appToken);
            return ResponseEntity.ok(new ApiResponseDTO<Object>(true, enrichedData, "Abogados externos obtenidos exitosamente"));
        }
        catch (Exception e) {
            return ResponseEntity.status((int)500).body(new ApiResponseDTO(false, e.getMessage()));
        }
    }

    private Object extractDropdownData(Object result, String contentKey) {
        try {
            Map resultMap;
            if (result instanceof Map && (resultMap = (Map)result).containsKey("data")) {
                Object data = resultMap.get("data");
                if (data instanceof Map) {
                    Map dataMap = (Map)data;
                    if (dataMap.containsKey(contentKey)) {
                        return dataMap.get(contentKey);
                    }
                } else if (data instanceof List) {
                    return data;
                }
            }
            return result;
        }
        catch (Exception e) {
            return result;
        }
    }

    private Object enrichWithCityNames(Object data, String appToken) {
        try {
            if (data instanceof List) {
                List list = (List)data;
                return list.stream().map(item -> {
                    if (item instanceof Map) {
                        HashMap<String, String> abogado = new HashMap<String, String>((Map)item);
                        String idCiudad = (String)abogado.get("idCiudad");
                        if (idCiudad != null && !idCiudad.trim().isEmpty()) {
                            String nombreCiudad = this.getCityName(idCiudad, appToken);
                            abogado.put("nombreCiudad", nombreCiudad);
                        } else {
                            abogado.put("nombreCiudad", "Sin ciudad");
                        }
                        return abogado;
                    }
                    return item;
                }).collect(Collectors.toList());
            }
            return data;
        }
        catch (Exception e) {
            System.out.println("Error enriching cities: " + e.getMessage());
            return data;
        }
    }

    private String getCityName(String idCiudad, String appToken) {
        try {
            List dataList;
            Map response;
            Object dataObj;
            System.out.println("Getting city name for ID: " + idCiudad);
            Object result = this.webClientBuilder.build().get().uri(this.parameterServiceUrl + "/parametros/ciudades/ciudad/" + idCiudad, new Object[0]).headers(headers -> headers.set("Authorization", "Bearer " + appToken)).retrieve().bodyToMono(Object.class).block();
            System.out.println("City API response: " + String.valueOf(result));
            if (result instanceof Map && (dataObj = (response = (Map)result).get("data")) instanceof List && !(dataList = (List)dataObj).isEmpty() && dataList.get(0) instanceof Map) {
                Map ciudad = (Map)dataList.get(0);
                String nombreCiudad = (String)ciudad.get("nombreCiudad");
                System.out.println("Found city name: " + nombreCiudad);
                return nombreCiudad != null ? nombreCiudad.trim() : "Ciudad ID: " + idCiudad;
            }
            return "Ciudad ID: " + idCiudad;
        }
        catch (Exception e) {
            System.out.println("Error getting city name: " + e.getMessage());
            return "Ciudad ID: " + idCiudad;
        }
    }
}

