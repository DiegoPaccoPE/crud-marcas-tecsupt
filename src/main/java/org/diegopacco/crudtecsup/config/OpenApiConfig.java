package org.diegopacco.crudtecsup.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.tags.Tag;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API CRUD de Marcas de Celulares - Tecsup")
                        .description("""
                                API REST para gestión de Marcas de Celulares.

                                Expone **dos implementaciones** del mismo CRUD:
                                - **`/api/jpa/marcas`** → Implementación con **Spring Data JPA** (JPQL)
                                - **`/api/native/marcas`** → Implementación **sin JPA** usando **Stored Procedures** de PostgreSQL via JdbcTemplate

                                Todos los endpoints de búsqueda (GET) soportan filtros opcionales por texto en múltiples columnas.
                                """)
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Tecsup")
                                .email("info@tecsup.edu.pe"))
                        .license(new License()
                                .name("MIT")
                                .url("https://opensource.org/licenses/MIT")))
                .tags(List.of(
                        new Tag().name("Marcas JPA")
                                .description("CRUD con Spring Data JPA"),
                        new Tag().name("Marcas Native (SP)")
                                .description("CRUD con Stored Procedures (sin JPA)")
                ));
    }
}
