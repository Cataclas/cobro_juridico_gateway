package com.bancoldex.cobrojuridico.application.ports;

import java.util.Map;

/**
 * Puerto para servicio backend.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
public interface BackendServicePort {

    Map<String, Object> forwardRequest(String endpoint, String method, Object body, String applicationToken);
}