package com.samael.demo.config;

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
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Hospital Management API")
                        .description(
                                "API RESTful para la gestión de citas médicas y administración hospitalaria. Permite el registro de pacientes, doctores, gestión de citas y seguimiento médico.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Hospital Development Team")
                                .email("dev@hospital.com")
                                .url("https://hospital.com"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080")
                                .description("Servidor de Desarrollo"),
                        new Server()
                                .url("https://api.hospital.com")
                                .description("Servidor de Producción")));
    }
}
