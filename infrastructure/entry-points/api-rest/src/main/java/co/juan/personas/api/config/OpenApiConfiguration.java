package co.juan.personas.api.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(info = @Info(
        title = "Gestión de personas",
        description = "Documentación de la API para gestionar personas"
))
public class OpenApiConfiguration {
}
