package com.rdutta.productionservice.common.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI apmpOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Animation Production Management Platform (APMP)")
                        .description("""
                                REST API for managing animation movie production.
                                
                                **Hierarchy:** Movie → Sequence → Shot → Task
                                
                                | Module   | Base URL                  | Description                        |
                                |----------|---------------------------|------------------------------------|
                                | Movie    | /api/v1/movies            | Manage movie projects               |
                                | Sequence | /api/v1/sequences         | Manage sequences within a movie     |
                                | Shot     | /api/v1/shots             | Manage shots within a sequence      |
                                | Task     | /api/v1/tasks             | Manage tasks assigned to a shot     |
                                """)
                        .version("0.0.1-SNAPSHOT")
                        .contact(new Contact()
                                .name("Raj Kumar Dutta")
                                .email("rdutta@apmp.dev"))
                        .license(new License()
                                .name("Proprietary")))
                .servers(List.of(
                        new Server().url("http://localhost:8080").description("Local Development")
                ));
    }
}
