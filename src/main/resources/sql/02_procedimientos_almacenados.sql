-- ============================================================
-- SCRIPT 02: Stored Procedures (Funciones) de PostgreSQL
-- Para el CRUD de Marcas sin JPA (implementación nativa)
-- ============================================================


-- ============================================================
-- FUNCIÓN: sp_buscar_marcas
-- Descripción: Búsqueda dinámica de marcas por criterios opcionales.
-- Los parámetros NULL son ignorados (no filtran).
-- Uso: SELECT * FROM sp_buscar_marcas('Apple', NULL, NULL);
-- ============================================================
CREATE OR REPLACE FUNCTION sp_buscar_marcas(
    p_nombre        VARCHAR DEFAULT NULL,
    p_pais_origen   VARCHAR DEFAULT NULL,
    p_descripcion   VARCHAR DEFAULT NULL
)
RETURNS TABLE (
    id              BIGINT,
    nombre          VARCHAR,
    pais_origen     VARCHAR,
    anio_fundacion  INTEGER,
    descripcion     TEXT,
    estado          BOOLEAN,
    fecha_creacion  TIMESTAMP
)
LANGUAGE plpgsql
AS $$
BEGIN
    RETURN QUERY
    SELECT
        m.id,
        m.nombre,
        m.pais_origen,
        m.anio_fundacion,
        m.descripcion,
        m.estado,
        m.fecha_creacion
    FROM marcas m
    WHERE
        (p_nombre       IS NULL OR m.nombre       ILIKE '%' || p_nombre       || '%')
        AND (p_pais_origen  IS NULL OR m.pais_origen  ILIKE '%' || p_pais_origen  || '%')
        AND (p_descripcion  IS NULL OR m.descripcion  ILIKE '%' || p_descripcion  || '%')
    ORDER BY m.id ASC;
END;
$$;


-- ============================================================
-- FUNCIÓN: sp_obtener_marca
-- Descripción: Obtiene una marca por su ID.
-- Uso: SELECT * FROM sp_obtener_marca(1);
-- ============================================================
CREATE OR REPLACE FUNCTION sp_obtener_marca(
    p_id BIGINT
)
RETURNS TABLE (
    id              BIGINT,
    nombre          VARCHAR,
    pais_origen     VARCHAR,
    anio_fundacion  INTEGER,
    descripcion     TEXT,
    estado          BOOLEAN,
    fecha_creacion  TIMESTAMP
)
LANGUAGE plpgsql
AS $$
BEGIN
    RETURN QUERY
    SELECT
        m.id,
        m.nombre,
        m.pais_origen,
        m.anio_fundacion,
        m.descripcion,
        m.estado,
        m.fecha_creacion
    FROM marcas m
    WHERE m.id = p_id;
END;
$$;


-- ============================================================
-- FUNCIÓN: sp_crear_marca
-- Descripción: Inserta una nueva marca y retorna el registro creado.
-- Uso: SELECT * FROM sp_crear_marca('Nokia', 'Finlandia', 1865, 'Empresa de telecomunicaciones', TRUE);
-- ============================================================
CREATE OR REPLACE FUNCTION sp_crear_marca(
    p_nombre        VARCHAR,
    p_pais_origen   VARCHAR,
    p_anio_fundacion INTEGER,
    p_descripcion   TEXT,
    p_estado        BOOLEAN DEFAULT TRUE
)
RETURNS TABLE (
    id              BIGINT,
    nombre          VARCHAR,
    pais_origen     VARCHAR,
    anio_fundacion  INTEGER,
    descripcion     TEXT,
    estado          BOOLEAN,
    fecha_creacion  TIMESTAMP
)
LANGUAGE plpgsql
AS $$
BEGIN
    RETURN QUERY
    INSERT INTO marcas (nombre, pais_origen, anio_fundacion, descripcion, estado, fecha_creacion)
    VALUES (p_nombre, p_pais_origen, p_anio_fundacion, p_descripcion, p_estado, NOW())
    RETURNING
        marcas.id,
        marcas.nombre,
        marcas.pais_origen,
        marcas.anio_fundacion,
        marcas.descripcion,
        marcas.estado,
        marcas.fecha_creacion;
END;
$$;


-- ============================================================
-- PROCEDIMIENTO: sp_actualizar_marca
-- Descripción: Actualiza los datos de una marca existente.
-- Uso: CALL sp_actualizar_marca(1, 'Apple Inc.', 'Estados Unidos', 1976, 'Empresa de tecnología', TRUE);
-- ============================================================
CREATE OR REPLACE PROCEDURE sp_actualizar_marca(
    p_id            BIGINT,
    p_nombre        VARCHAR,
    p_pais_origen   VARCHAR,
    p_anio_fundacion INTEGER,
    p_descripcion   TEXT,
    p_estado        BOOLEAN
)
LANGUAGE plpgsql
AS $$
BEGIN
    UPDATE marcas
    SET
        nombre          = p_nombre,
        pais_origen     = p_pais_origen,
        anio_fundacion  = p_anio_fundacion,
        descripcion     = p_descripcion,
        estado          = p_estado
    WHERE id = p_id;

    IF NOT FOUND THEN
        RAISE EXCEPTION 'Marca con id % no encontrada', p_id;
    END IF;
END;
$$;


-- ============================================================
-- PROCEDIMIENTO: sp_eliminar_marca
-- Descripción: Elimina una marca por su ID.
-- Uso: CALL sp_eliminar_marca(1);
-- ============================================================
CREATE OR REPLACE PROCEDURE sp_eliminar_marca(
    p_id BIGINT
)
LANGUAGE plpgsql
AS $$
BEGIN
    DELETE FROM marcas WHERE id = p_id;

    IF NOT FOUND THEN
        RAISE EXCEPTION 'Marca con id % no encontrada', p_id;
    END IF;
END;
$$;


-- ============================================================
-- Verificación de los stored procedures creados
-- ============================================================
SELECT
    routine_name,
    routine_type,
    data_type AS returns
FROM information_schema.routines
WHERE routine_schema = 'public'
  AND routine_name LIKE 'sp_%'
ORDER BY routine_name;
