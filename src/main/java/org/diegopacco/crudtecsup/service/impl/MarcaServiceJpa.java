package org.diegopacco.crudtecsup.service.impl;

import org.diegopacco.crudtecsup.model.Marca;
import org.diegopacco.crudtecsup.repository.MarcaRepository;
import org.diegopacco.crudtecsup.service.MarcaService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Implementación del servicio usando Spring Data JPA.
 * Usa JPQL para la búsqueda dinámica.
 */
@Service("marcaServiceJpa")
@Transactional
public class MarcaServiceJpa implements MarcaService {

    private final MarcaRepository repository;

    public MarcaServiceJpa(MarcaRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Marca> buscarTodos() {
        return repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Marca> buscar(String nombre, String paisOrigen, String descripcion) {
        return repository.buscarPorCriterios(nombre, paisOrigen, descripcion);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Marca> buscarPorId(Long id) {
        return repository.findById(id);
    }

    @Override
    public Marca crear(Marca marca) {
        return repository.save(marca);
    }

    @Override
    public Marca actualizar(Long id, Marca marca) {
        Marca existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Marca no encontrada con id: " + id));
        existente.setNombre(marca.getNombre());
        existente.setPaisOrigen(marca.getPaisOrigen());
        existente.setAnioFundacion(marca.getAnioFundacion());
        existente.setDescripcion(marca.getDescripcion());
        existente.setEstado(marca.getEstado());
        return repository.save(existente);
    }

    @Override
    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Marca no encontrada con id: " + id);
        }
        repository.deleteById(id);
    }
}
