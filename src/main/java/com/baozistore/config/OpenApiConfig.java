package com.baozistore.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI baoziStoreOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("Baozi Store API")
                .description("API REST para controle de clientes, produtos e pedidos da Baozi Store.")
                .version("1.0.0"));
    }
}
