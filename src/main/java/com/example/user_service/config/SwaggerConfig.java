package com.example.user_service.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI(@Value("${gateway.url:http://localhost:8080}") String gatewayUrl) {
        return new OpenAPI()
                .addServersItem(new Server().url(gatewayUrl))
                .info(new Info()
                    .title("User Service")
                    .version("1.0"));

    }
}
