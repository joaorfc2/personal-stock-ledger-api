package org.example.personalstockledgerapi.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(info = @Info(
        title = "Personal Stock Ledger API",
        version = "v1",
        description = "Registro e consulta de operacoes de compra e venda de ativos"
))
public class OpenApiConfig {
}
