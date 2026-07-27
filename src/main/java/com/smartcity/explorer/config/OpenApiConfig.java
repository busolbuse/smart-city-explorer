package com.smartcity.explorer.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI smartCityOpenAPI() {
        return new OpenAPI()
                .info(new Info().title("Smart-City Explorer API v2.0")
                        .description("Smart-City Explorer API service with PostGIS and Elasticsearch integration")
                        .version("v2.0"));
    }
}
