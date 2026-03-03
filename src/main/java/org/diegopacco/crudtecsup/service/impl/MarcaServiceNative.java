package org.diegopacco.crudtecsup.service.impl;

import org.diegopacco.crudtecsup.model.Marca;
import org.diegopacco.crudtecsup.repository.MarcaRepositoryNative;
import org.diegopacco.crudtecsup.service.MarcaService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Implementación del servicio usando Stored Procedures (sin JPA).
 * Usa JdbcTemplate para llamar a los procedimientos almacenados de PostgreSQL.
 */
@Service("marcaServiceNative")
public class MarcaServiceNative implements MarcaService {

    private final MarcaRepositoryNative repository;

    public MarcaServiceNative(MarcaRepositoryNative repository) {
        this.repository = repository;
    }

    @Override
    public List<Marca> buscarTodos() {
        return repository.buscarPorCriterios(null, null, null);
    }

    @Override
    public List<Marca> buscar(String nombre, String paisOrigen, String descripcion) {
        return repository.buscarPorCriterios(nombre, paisOrigen, descripcion);
    }

    @Override
    public Optional<Marca> buscarPorId(Long id) {
        return repository.buscarPorId(id);
    }

    @Override
    public Marca crear(Marca marca) {
        return repository.crear(marca);
    }

    @Override
    public Marca actualizar(Long id, Marca marca) {
        repository.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Marca no encontrada con id: " + id));
        repository.actualizar(id, marca);
        return repository.buscarPorId(id).orElseThrow();
    }

    @Override
    public void eliminar(Long id) {
        repository.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Marca no encontrada con id: " + id));
        repository.eliminar(id);
    }
}
