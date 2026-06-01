package com.demo.customer.account.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customerOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Customer Account Management API")
                        .description("CRUD APIs for Customer Accounts")
                        .version("1.0")
                        .contact(new Contact()
                                .name("Nikhil Vamshi")
                                .email("support@customer.com")))
                .externalDocs(new ExternalDocumentation()
                        .description("Project Documentation"));
    }
}