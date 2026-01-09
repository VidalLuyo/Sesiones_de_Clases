package pe.edu.vg.Sistema.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Configuración de Swagger/OpenAPI
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Sistema de Ventas con API")
                        .version("1.0.0")
                        .description("API REST")
                        .contact(new Contact()
                                .name("SistemadeVentas VG")
                                .email("jesus.luyoc@vallegrande.edu.pe")));
    }
}