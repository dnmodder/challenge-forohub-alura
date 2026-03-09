package com.aluracursos.forohub.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI foroHubOpenAPI() {
        final String securitySchemeName = "bearerAuth";

        return new OpenAPI()
                .info(new Info()
                        .title("ForoHub API")
                        .description("Documentacion interactiva de endpoints de ForoHub")
                        .version("v1")
                        .contact(new Contact().name("ForoHub Team"))
                        .license(new License().name("Uso academico")))
                .components(new Components()
                        .addSecuritySchemes(securitySchemeName,
                                new SecurityScheme()
                                        .name("Authorization")
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                                        .in(SecurityScheme.In.HEADER)))
                .addSecurityItem(new SecurityRequirement().addList(securitySchemeName));
    }

    @Bean
    public OpenApiCustomizer loginWithoutSecurityLock() {
        return openApi -> {
            if (openApi.getPaths() == null || openApi.getPaths().get("/login") == null) {
                return;
            }
            if (openApi.getPaths().get("/login").getPost() != null) {
                openApi.getPaths().get("/login").getPost().setSecurity(List.of());
            }
        };
    }
}
