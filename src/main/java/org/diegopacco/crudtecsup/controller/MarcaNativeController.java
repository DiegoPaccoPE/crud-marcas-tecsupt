package org.diegopacco.crudtecsup.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.diegopacco.crudtecsup.model.Marca;
import org.diegopacco.crudtecsup.service.MarcaService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Controlador REST que usa la implementación NATIVA (Stored Procedures).
 * Base path: /api/native/marcas
 */
@RestController
@RequestMapping("/api/native/marcas")
@Tag(name = "Marcas Native (SP)", description = "CRUD con Stored Procedures (sin JPA)")
@CrossOrigin(origins = "*")
public class MarcaNativeController {

    private final MarcaService service;

    public MarcaNativeController(@Qualifier("marcaServiceNative") MarcaService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Buscar marcas via Stored Procedure",
               description = "Llama a la función sp_buscar_marcas() de PostgreSQL. Los filtros son opcionales.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de marcas encontradas")
    })
    public ResponseEntity<List<Marca>> buscar(
            @Parameter(description = "Filtro por nombre")
            @RequestParam(required = false) String nombre,
            @Parameter(description = "Filtro por país de origen")
            @RequestParam(required = false) String paisOrigen,
            @Parameter(description = "Filtro por descripción")
            @RequestParam(required = false) String descripcion) {

        List<Marca> marcas = service.buscar(nombre, paisOrigen, descripcion);
        return ResponseEntity.ok(marcas);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener marca por ID via Stored Procedure",
               description = "Llama a la función sp_obtener_marca()")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Marca encontrada"),
            @ApiResponse(responseCode = "404", description = "Marca no encontrada")
    })
    public ResponseEntity<Marca> buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Crear marca via Stored Procedure",
               description = "Llama a la función sp_crear_marca()")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Marca creada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    public ResponseEntity<Marca> crear(@Valid @RequestBody Marca marca) {
        Marca creada = service.crear(marca);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar marca via Stored Procedure",
               description = "Llama al procedimiento sp_actualizar_marca()")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Marca actualizada"),
            @ApiResponse(responseCode = "404", description = "Marca no encontrada")
    })
    public ResponseEntity<?> actualizar(@PathVariable Long id, @Valid @RequestBody Marca marca) {
        try {
            Marca actualizada = service.actualizar(id, marca);
            return ResponseEntity.ok(actualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar marca via Stored Procedure",
               description = "Llama al procedimiento sp_eliminar_marca()")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Marca eliminada"),
            @ApiResponse(responseCode = "404", description = "Marca no encontrada")
    })
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            service.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }
}
