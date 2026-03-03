package org.diegopacco.crudtecsup.repository;

import org.diegopacco.crudtecsup.model.Marca;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio NATIVO para la entidad Marca.
 * Usa JdbcTemplate para llamar a los Stored Procedures de PostgreSQL.
 * Esta es la implementación SIN JPA.
 */
@Repository
public class MarcaRepositoryNative {

    private final JdbcTemplate jdbcTemplate;

    public MarcaRepositoryNative(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // RowMapper reutilizable para convertir ResultSet -> Marca
    private final RowMapper<Marca> marcaRowMapper = new RowMapper<Marca>() {
        @Override
        public Marca mapRow(ResultSet rs, int rowNum) throws SQLException {
            Marca marca = new Marca();
            marca.setId(rs.getLong("id"));
            marca.setNombre(rs.getString("nombre"));
            marca.setPaisOrigen(rs.getString("pais_origen"));
            marca.setAnioFundacion(rs.getObject("anio_fundacion", Integer.class));
            marca.setDescripcion(rs.getString("descripcion"));
            marca.setEstado(rs.getBoolean("estado"));
            var ts = rs.getTimestamp("fecha_creacion");
            if (ts != null) marca.setFechaCreacion(ts.toLocalDateTime());
            return marca;
        }
    };

    /** Llama a sp_buscar_marcas para búsqueda dinámica */
    public List<Marca> buscarPorCriterios(String nombre, String paisOrigen, String descripcion) {
        String sql = "SELECT * FROM sp_buscar_marcas(?, ?, ?)";
        return jdbcTemplate.query(sql, marcaRowMapper,
                emptyToNull(nombre),
                emptyToNull(paisOrigen),
                emptyToNull(descripcion));
    }

    /** Llama a sp_obtener_marca para obtener por ID */
    public Optional<Marca> buscarPorId(Long id) {
        String sql = "SELECT * FROM sp_obtener_marca(?)";
        List<Marca> result = jdbcTemplate.query(sql, marcaRowMapper, id);
        return result.isEmpty() ? Optional.empty() : Optional.of(result.get(0));
    }

    /** Llama a sp_crear_marca para insertar una nueva marca */
    public Marca crear(Marca marca) {
        String sql = "SELECT * FROM sp_crear_marca(?, ?, ?, ?, ?)";
        List<Marca> result = jdbcTemplate.query(sql, marcaRowMapper,
                marca.getNombre(),
                marca.getPaisOrigen(),
                marca.getAnioFundacion(),
                marca.getDescripcion(),
                marca.getEstado() != null ? marca.getEstado() : true);
        return result.get(0);
    }

    /** Llama a sp_actualizar_marca para actualizar una marca */
    public void actualizar(Long id, Marca marca) {
        String sql = "CALL sp_actualizar_marca(?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql,
                id,
                marca.getNombre(),
                marca.getPaisOrigen(),
                marca.getAnioFundacion(),
                marca.getDescripcion(),
                marca.getEstado() != null ? marca.getEstado() : true);
    }

    /** Llama a sp_eliminar_marca para eliminar por ID */
    public void eliminar(Long id) {
        String sql = "CALL sp_eliminar_marca(?)";
        jdbcTemplate.update(sql, id);
    }

    private String emptyToNull(String val) {
        return (val == null || val.isBlank()) ? null : val;
    }
}
