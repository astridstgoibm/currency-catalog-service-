package com.scotiabank.bcs.currencycatalog.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración de Springdoc OpenAPI.
 * Registra el esquema de seguridad Bearer JWT y los metadatos de la API.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI currencyCatalogOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("currency-catalog")
                        .version("v1")
                        .description("BCS API para consulta de catálogo de monedas "
                                + "conforme a estándares ISO 4217 y país ISO 3166-1 alpha-2"))
                .components(new Components()
                        .addSecuritySchemes("bearer_auth",
                                new SecurityScheme()
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")));
    }
}
