package org.diegopacco.crudtecsup.service;

import org.diegopacco.crudtecsup.model.Marca;

import java.util.List;
import java.util.Optional;

/**
 * Interfaz del servicio de Marcas.
 * Tiene dos implementaciones: JPA y Native (Stored Procedures).
 */
public interface MarcaService {

    List<Marca> buscarTodos();

    List<Marca> buscar(String nombre, String paisOrigen, String descripcion);

    Optional<Marca> buscarPorId(Long id);

    Marca crear(Marca marca);

    Marca actualizar(Long id, Marca marca);

    void eliminar(Long id);
}
