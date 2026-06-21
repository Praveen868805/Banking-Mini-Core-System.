package com.example.demo.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.*;
import org.springframework.context.annotation.*;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI bankingOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Banking Mini Core System")
                        .description(
                                "Enterprise Banking REST APIs")
                        .version("1.0"));
    }
}