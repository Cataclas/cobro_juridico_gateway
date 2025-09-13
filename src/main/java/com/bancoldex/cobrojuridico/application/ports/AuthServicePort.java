package com.bancoldex.cobrojuridico.application.ports;

import com.bancoldex.cobrojuridico.domain.entities.UserSession;

/**
 * Puerto para servicio de autenticación.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
public interface AuthServicePort {

    UserSession validateToken(String token);
    
    String generateApplicationToken(String userId);
    
    boolean validateUserToken(String token);
}