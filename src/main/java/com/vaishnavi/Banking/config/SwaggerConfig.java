package com.vaishnavi.Banking.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

    @Configuration
    public class SwaggerConfig {

        @Bean
        public OpenAPI bankingOpenAPI() {
            return new OpenAPI()
                    .info(new Info()
                            .title("Banking Application API")
                            .description("Spring Boot Banking System with Swagger, Validation and JPA")
                            .version("1.0"));
        }
    }


