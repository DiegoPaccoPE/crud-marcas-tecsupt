-- ============================================================
-- SCRIPT 01: Creación de la base de datos y tabla "marcas"
-- Base de datos: PostgreSQL
-- Proyecto: CRUD Marcas de Celulares - Tecsup
-- ============================================================

-- 1. Crear la base de datos (ejecutar conectado a postgres o template1)
-- CREATE DATABASE crud_tecsup
--     WITH ENCODING = 'UTF8'
--     LC_COLLATE = 'es_PE.UTF-8'
--     LC_CTYPE = 'es_PE.UTF-8'
--     TEMPLATE = template0;

-- 2. Conectarse a la base de datos y ejecutar:

-- Tabla principal de marcas
CREATE TABLE IF NOT EXISTS marcas (
    id              BIGSERIAL       PRIMARY KEY,
    nombre          VARCHAR(100)    NOT NULL,
    pais_origen     VARCHAR(100),
    anio_fundacion  INTEGER,
    descripcion     TEXT,
    estado          BOOLEAN         NOT NULL DEFAULT TRUE,
    fecha_creacion  TIMESTAMP       NOT NULL DEFAULT NOW()
);

-- Índices para mejorar las búsquedas por texto
CREATE INDEX IF NOT EXISTS idx_marcas_nombre
    ON marcas USING gin(to_tsvector('spanish', nombre));

CREATE INDEX IF NOT EXISTS idx_marcas_pais_origen
    ON marcas (pais_origen);

COMMENT ON TABLE marcas IS 'Catálogo de marcas de celulares';
COMMENT ON COLUMN marcas.id IS 'Identificador único autogenerado';
COMMENT ON COLUMN marcas.nombre IS 'Nombre de la marca (ej: Apple, Samsung)';
COMMENT ON COLUMN marcas.pais_origen IS 'País de origen de la empresa';
COMMENT ON COLUMN marcas.anio_fundacion IS 'Año en que fue fundada la empresa';
COMMENT ON COLUMN marcas.descripcion IS 'Descripción general de la marca';
COMMENT ON COLUMN marcas.estado IS 'TRUE = activa, FALSE = inactiva';
COMMENT ON COLUMN marcas.fecha_creacion IS 'Fecha y hora de registro en el sistema';
