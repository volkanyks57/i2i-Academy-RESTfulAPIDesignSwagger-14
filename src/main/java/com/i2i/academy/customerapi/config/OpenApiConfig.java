package com.i2i.academy.customerapi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customerApiOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Customer API")
                        .description("RESTful API for managing customer data - i2i Academy Homework 14")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Volkan Yuksel")
                                .email("volkan@example.com")));
    }
}