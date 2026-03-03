package org.diegopacco.crudtecsup.repository;

import org.diegopacco.crudtecsup.model.Marca;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio JPA para la entidad Marca.
 * Usa Spring Data JPA con consultas JPQL personalizadas para la búsqueda.
 */
@Repository
public interface MarcaRepository extends JpaRepository<Marca, Long> {

    /**
     * Búsqueda dinámica por nombre, país de origen y/o descripción.
     * Los parámetros nulos o vacíos son ignorados en el filtro.
     */
    @Query("SELECT m FROM Marca m WHERE " +
           "(:nombre IS NULL OR :nombre = '' OR LOWER(m.nombre) LIKE LOWER(CONCAT('%', :nombre, '%'))) AND " +
           "(:paisOrigen IS NULL OR :paisOrigen = '' OR LOWER(m.paisOrigen) LIKE LOWER(CONCAT('%', :paisOrigen, '%'))) AND " +
           "(:descripcion IS NULL OR :descripcion = '' OR LOWER(m.descripcion) LIKE LOWER(CONCAT('%', :descripcion, '%'))) " +
           "ORDER BY m.id ASC")
    List<Marca> buscarPorCriterios(
            @Param("nombre") String nombre,
            @Param("paisOrigen") String paisOrigen,
            @Param("descripcion") String descripcion
    );
}
