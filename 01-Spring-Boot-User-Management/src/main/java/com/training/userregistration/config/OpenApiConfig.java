package com.training.userregistration.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(info = @Info(
        title = "User Registration API",
        version = "1.0",
        description = "REST API for registering and managing users"
))
public class OpenApiConfig {
}
