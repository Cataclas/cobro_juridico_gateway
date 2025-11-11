package com.bancoldex.cobrojuridico.infrastructure.clients;

import com.bancoldex.cobrojuridico.application.ports.BackendServicePort;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.http.client.MultipartBodyBuilder;
import org.springframework.stereotype.Component;
import org.springframework.util.MultiValueMap;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class BackendServiceClient
implements BackendServicePort {
    private static final Logger logger = LoggerFactory.getLogger(BackendServiceClient.class);
    private final WebClient webClient;
    private final String backendServiceUrl;

    public BackendServiceClient(@Value(value="${services.backend.url}") String backendServiceUrl) {
        this.backendServiceUrl = backendServiceUrl;
        this.webClient = WebClient.builder().baseUrl(backendServiceUrl).build();
    }

    @Override
    public Map<String, Object> forwardRequest(String endpoint, String method, Object body, String applicationToken) {
        return forwardRequest(endpoint, method, body, applicationToken, null);
    }

    @Override
    public Map<String, Object> forwardRequest(String endpoint, String method, Object body, String applicationToken, String userId) {
        try {
            logger.debug("Enviando {} a: {}{}", method, this.backendServiceUrl, endpoint);
            
            WebClient.RequestBodySpec requestSpec = webClient.method(HttpMethod.valueOf(method.toUpperCase()))
                    .uri(endpoint)
                    .header("Authorization", "Bearer " + applicationToken);
            
            if (userId != null) {
                requestSpec = requestSpec.header("X-Usuario", userId);
            }
            
            Map<String, Object> response;
            if ("GET".equalsIgnoreCase(method) || "DELETE".equalsIgnoreCase(method)) {
                response = requestSpec.retrieve().bodyToMono(Map.class).block();
            } else {
                response = requestSpec.bodyValue(body != null ? body : "{}")
                        .retrieve().bodyToMono(Map.class).block();
            }
            
            logger.debug("Respuesta recibida del backend: success={}", response != null ? response.get("success") : "null");
            return response != null ? response : Map.of("success", false, "message", "Respuesta nula del backend");
        }
        catch (Exception e) {
            logger.error("Error en comunicación con backend {}{}: {}", this.backendServiceUrl, endpoint, e.getMessage(), e);
            throw new RuntimeException("Error al comunicarse con el backend: " + e.getMessage(), e);
        }
    }

    @Override
    public void updateCaso(String idCaso, Map<String, Object> casoData) {
        this.forwardRequest("/casos/" + idCaso, "PUT", casoData, "");
    }

    @Override
    public void updateContraparte(String idContraparte, Object contraparteData) {
        this.forwardRequest("/contrapartes/" + idContraparte, "PUT", contraparteData, "");
    }

    @Override
    public void updateAvalista(String idAvalista, Object avalistaData) {
        this.forwardRequest("/avalistas/" + idAvalista, "PUT", avalistaData, "");
    }

    @Override
    public String createAvalista(Object avalistaData) {
        Map<String, Object> response = this.forwardRequest("/avalistas", "POST", avalistaData, "");
        return (String)response.get("id");
    }

    @Override
    public void associateAvalistaToCaso(String idCaso, String idAvalista) {
        Map<String, String> data = Map.of("idCaso", idCaso, "idAvalista", idAvalista);
        this.forwardRequest("/avalistas-caso", "POST", data, "");
    }

    @Override
    public void updateContrato(String idContrato, Object contratoData) {
        this.forwardRequest("/contratos/" + idContrato, "PUT", contratoData, "");
    }

    @Override
    public String createContrato(Object contratoData) {
        Map<String, Object> response = this.forwardRequest("/contratos", "POST", contratoData, "");
        return (String)response.get("id");
    }

    @Override
    public void associateContratoToCaso(String idCaso, String idContrato) {
        Map<String, String> data = Map.of("idCaso", idCaso, "idContrato", idContrato);
        this.forwardRequest("/contratos-caso", "POST", data, "");
    }

    @Override
    public void updateEtapaCaso(String idEtapaCaso, Map<String, Object> etapaData) {
        this.forwardRequest("/etapas-casos/" + idEtapaCaso, "PUT", etapaData, "");
    }

    @Override
    public void updateValorCampoEtapa(String idValor, Map<String, Object> campoData) {
        this.forwardRequest("/valores-campos-etapa/" + idValor, "PUT", campoData, "");
    }

    @Override
    public void createDocumentoEtapa(Map<String, Object> documentoData) {
        this.forwardRequest("/documentos-etapa", "POST", documentoData, "");
    }

    @Override
    public Map<String, Object> forwardMultipartRequest(String endpoint, String method, MultipartFile archivo, 
                                                      Map<String, Object> params, String applicationToken, String userId) {
        try {
            logger.debug("Enviando {} multipart a: {}{}", method, this.backendServiceUrl, endpoint);
            
            MultipartBodyBuilder builder = new MultipartBodyBuilder();
            builder.part("archivo", archivo.getResource());
            
            params.forEach((key, value) -> {
                if (value != null) {
                    builder.part(key, value);
                }
            });
            
            MultiValueMap<String, HttpEntity<?>> multipartBody = builder.build();
            
            Map<String, Object> response = webClient.method(HttpMethod.valueOf(method.toUpperCase()))
                    .uri(endpoint)
                    .header("Authorization", "Bearer " + applicationToken)
                    .header("X-Usuario", userId)
                    .body(BodyInserters.fromMultipartData(multipartBody))
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();
            
            logger.debug("Respuesta multipart recibida del backend: success={}", response != null ? response.get("success") : "null");
            return response != null ? response : Map.of("success", false, "message", "Respuesta nula del backend");
            
        } catch (Exception e) {
            logger.error("Error en comunicación multipart con backend {}{}: {}", this.backendServiceUrl, endpoint, e.getMessage(), e);
            throw new RuntimeException("Error al comunicarse con el backend: " + e.getMessage(), e);
        }
    }

    @Override
    public Resource forwardDownloadRequest(String endpoint, String applicationToken) {
        return forwardDownloadRequest(endpoint, applicationToken, null);
    }

    public Resource forwardDownloadRequest(String endpoint, String applicationToken, Object body) {
        try {
            logger.debug("Enviando POST download a: {}{}", this.backendServiceUrl, endpoint);
            
            WebClient.RequestBodySpec requestSpec = webClient.post()
                    .uri(endpoint)
                    .header("Authorization", "Bearer " + applicationToken)
                    .contentType(MediaType.APPLICATION_JSON);
            
            Resource resource;
            if (body != null) {
                resource = requestSpec.bodyValue(body)
                        .retrieve()
                        .bodyToMono(Resource.class)
                        .block();
            } else {
                resource = requestSpec.bodyValue("{}")
                        .retrieve()
                        .bodyToMono(Resource.class)
                        .block();
            }
            
            logger.debug("Recurso de descarga recibido del backend");
            return resource;
            
        } catch (Exception e) {
            logger.error("Error en descarga desde backend {}{}: {}", this.backendServiceUrl, endpoint, e.getMessage(), e);
            throw new RuntimeException("Error al descargar desde el backend: " + e.getMessage(), e);
        }
    }
}

