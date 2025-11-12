package com.reserva.condominios.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    final String securitySchemeName = "bearerAuth";

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("API para el condominio la reserva")
                .version("1.0.0")
                .description("Documentación del API para los servicios de la reserva")
                .termsOfService("https://desarrollourbano.irapuato.gob.mx/wp-content/uploads/2024/05/Plano-Modificacion-de-Traza-La-Reserva.pdf")
                .contact(new Contact()
                    .name("Soporte Técnico")
                    .email("dfrankmireles@outlook.com")
                    .url("https://outlook.com"))
                .license(new License()
                    .name("Apache 2.0")
                    .url("http://springdoc.org"))
            )
            .servers(List.of(
                new Server().url("http://localhost:8080").description("Servidor local")
            ))
            .externalDocs(new ExternalDocumentation()
                .description("Documentación extra")
                .url("https://desarrollourbano.irapuato.gob.mx/wp-content/uploads/2024/05/Plano-Modificacion-de-Traza-La-Reserva.pdf"))
             .addSecurityItem(new SecurityRequirement().addList(securitySchemeName))
            .components(new Components()
                .addSecuritySchemes(securitySchemeName,
                    new SecurityScheme()
                        .name(securitySchemeName)
                        .type(SecurityScheme.Type.HTTP)
                        .scheme("bearer")
                        .bearerFormat("JWT")
                )
            );
    }
}
