package org.treatments.platform.u202121579.pc24341u202121579.shared.infrastructure.documentation.openapi.configuration;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration class for OpenAPI documentation.
 */
@Configuration
public class OpenApiConfiguration {
    /**
     * Configures the OpenAPI documentation for the Open Treatment API
     *
     * @return an OpenAPI object with the configured settings
     */
    @Bean
    public OpenAPI learningPlatformOpenApi() {
        // General configuration
        var openApi = new OpenAPI();
        openApi
                .info(new Info()
                        .title("Open Treatment API")
                        .description("REST API documentation for Open Treatment platform. "
                                + "This API allows management of diseases, treatments, diagnoses, "
                                + "and related healthcare resources.")
                        .version("v1.0.0")
                        .license(new License().name("Apache 2.0")
                                .url("https://springdoc.org")))
                .externalDocs(new ExternalDocumentation()
                        .description("Open Treatment GitHub Repository")
                        .url("https://github.com/your-repo/open-treatment-api"));
        return openApi;
    }
}
