package com.bancoldex.cobrojuridico.infrastructure.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    // Configuración web sin interceptor de auditoría para evitar duplicación
}