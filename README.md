# CRUD de Marcas de Celulares — Tecsup

Proyecto Spring Boot MVC con dos implementaciones de CRUD para la entidad **Marca**:
- **Implementación JPA** → Spring Data JPA con JPQL
- **Implementación Native** → JdbcTemplate llamando a **Stored Procedures** de PostgreSQL

---

## Tecnologías

| Tecnología | Versión | Uso |
|---|---|---|
| Java | 21 | Lenguaje |
| Spring Boot | 4.0.3 | Framework principal |
| Spring Data JPA | ↑ | Implementación JPA |
| JdbcTemplate | ↑ | Implementación sin JPA |
| Hibernate | 7.x | ORM |
| PostgreSQL | 15+ | Base de datos |
| Thymeleaf | ↑ | Motor de plantillas |
| Bootstrap 5.3 | CDN | Interfaz de usuario |
| SpringDoc OpenAPI | 2.8.6 | Swagger UI |
| Lombok | ↑ | Reducción de boilerplate |

---

## Estructura del Proyecto

```
crud-tecsup/
├── src/
│   ├── main/
│   │   ├── java/org/diegopacco/crudtecsup/
│   │   │   ├── CrudTecsupApplication.java       ← Clase principal
│   │   │   ├── config/
│   │   │   │   └── OpenApiConfig.java            ← Configuración Swagger
│   │   │   ├── model/
│   │   │   │   └── Marca.java                    ← Entidad JPA
│   │   │   ├── repository/
│   │   │   │   ├── MarcaRepository.java          ← Repositorio JPA (Spring Data)
│   │   │   │   └── MarcaRepositoryNative.java    ← Repositorio JDBC (Stored Procs)
│   │   │   ├── service/
│   │   │   │   ├── MarcaService.java             ← Interfaz del servicio
│   │   │   │   └── impl/
│   │   │   │       ├── MarcaServiceJpa.java      ← Impl. JPA
│   │   │   │       └── MarcaServiceNative.java   ← Impl. Stored Procedures
│   │   │   └── controller/
│   │   │       ├── MarcaViewController.java      ← Controlador Thymeleaf (vistas)
│   │   │       ├── MarcaJpaController.java       ← REST API /api/jpa/marcas
│   │   │       └── MarcaNativeController.java    ← REST API /api/native/marcas
│   │   └── resources/
│   │       ├── application.properties            ← Configuración
│   │       ├── sql/
│   │       │   ├── 01_crear_tabla.sql            ← DDL de la tabla marcas
│   │       │   ├── 02_procedimientos_almacenados.sql ← Stored Procedures
│   │       │   └── 03_datos_semilla.sql          ← Datos de prueba
│   │       └── templates/
│   │           └── marcas/
│   │               └── index.html               ← Interfaz web principal
├── pom.xml
└── README.md
```

---

## Modelo de Datos — Tabla `marcas`

| Columna | Tipo | Descripción |
|---|---|---|
| `id` | BIGSERIAL PK | Identificador autogenerado |
| `nombre` | VARCHAR(100) NOT NULL | Nombre de la marca |
| `pais_origen` | VARCHAR(100) | País de origen |
| `anio_fundacion` | INTEGER | Año de fundación |
| `descripcion` | TEXT | Descripción general |
| `estado` | BOOLEAN DEFAULT TRUE | Activo / Inactivo |
| `fecha_creacion` | TIMESTAMP DEFAULT NOW() | Fecha de registro |

---

## Stored Procedures

| Procedimiento / Función | Tipo | Descripción |
|---|---|---|
| `sp_buscar_marcas(nombre, pais_origen, descripcion)` | FUNCTION | Búsqueda dinámica multi-columna |
| `sp_obtener_marca(id)` | FUNCTION | Obtiene una marca por ID |
| `sp_crear_marca(nombre, pais_origen, anio, desc, estado)` | FUNCTION | Inserta y retorna la nueva marca |
| `sp_actualizar_marca(id, ...)` | PROCEDURE | Actualiza una marca existente |
| `sp_eliminar_marca(id)` | PROCEDURE | Elimina una marca por ID |

---

## Cómo Levantar el Proyecto

### Pre-requisitos

- Java 21 instalado ([descargar](https://adoptium.net/))
- PostgreSQL 15+ instalado y corriendo
- Maven 3.9+ (o usar el wrapper `./mvnw` incluido)

---

### Paso 1 — Crear la base de datos PostgreSQL

Abre **pgAdmin** o una terminal `psql` y ejecuta:

```sql
CREATE DATABASE crud_tecsup
    WITH ENCODING = 'UTF8'
    TEMPLATE = template0;
```

---

### Paso 2 — Crear la tabla

Conéctate a la base de datos `crud_tecsup` y ejecuta el script:

```bash
psql -U postgres -d crud_tecsup -f src/main/resources/sql/01_crear_tabla.sql
```

O bien, en pgAdmin: abre el archivo `01_crear_tabla.sql` y ejecútalo.

---

### Paso 3 — Crear los Stored Procedures

```bash
psql -U postgres -d crud_tecsup -f src/main/resources/sql/02_procedimientos_almacenados.sql
```

> **Importante**: Este paso es necesario para que funcione la implementación "Native (SP)".

---

### Paso 4 — Cargar datos de prueba (opcional)

```bash
psql -U postgres -d crud_tecsup -f src/main/resources/sql/03_datos_semilla.sql
```

Esto cargará 10 marcas de celulares populares (Apple, Samsung, Xiaomi, etc.).

---

### Paso 5 — Configurar credenciales

Edita el archivo `src/main/resources/application.properties` y ajusta:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/crud_tecsup
spring.datasource.username=postgres     ← tu usuario de PostgreSQL
spring.datasource.password=postgres     ← tu contraseña de PostgreSQL
```

---

### Paso 6 — Compilar y ejecutar

```bash
# Con el wrapper de Maven (sin instalar Maven globalmente)
./mvnw spring-boot:run

# O si tienes Maven instalado
mvn spring-boot:run
```

---

### Paso 7 — Acceder a la aplicación

| URL | Descripción |
|---|---|
| http://localhost:8080 | Interfaz web principal |
| http://localhost:8080/marcas | Interfaz web (ruta alternativa) |
| http://localhost:8080/swagger-ui.html | Documentación Swagger UI |
| http://localhost:8080/v3/api-docs | OpenAPI JSON |

---

## Endpoints REST

### Implementación JPA → `/api/jpa/marcas`

| Método | URL | Descripción |
|---|---|---|
| GET | `/api/jpa/marcas` | Listar todas las marcas |
| GET | `/api/jpa/marcas?nombre=Apple` | Buscar por nombre |
| GET | `/api/jpa/marcas?nombre=App&paisOrigen=EEUU` | Buscar por múltiples columnas |
| GET | `/api/jpa/marcas/{id}` | Obtener por ID |
| POST | `/api/jpa/marcas` | Crear nueva marca |
| PUT | `/api/jpa/marcas/{id}` | Actualizar marca |
| DELETE | `/api/jpa/marcas/{id}` | Eliminar marca |

### Implementación Nativa (Stored Procedures) → `/api/native/marcas`

Los mismos endpoints pero en `/api/native/marcas`.

### Ejemplo de body para POST / PUT

```json
{
  "nombre": "Realme",
  "paisOrigen": "China",
  "anioFundacion": 2018,
  "descripcion": "Marca de smartphones enfocada en jóvenes con buena relación precio-calidad.",
  "estado": true
}
```

---

## Interfaz de Usuario

La UI incluye:
- **Buscador en tiempo real** por `nombre`, `pais_origen` y `descripcion` (con debounce)
- **Selector de implementación** (JPA ↔ Stored Procedures) en tiempo real
- **Tabla** con todos los campos, badges de estado y botones de acción
- **Modal de crear/editar** con validación del formulario
- **Modal de confirmación de eliminación** con advertencia
- **Toast notifications** para retroalimentación de acciones

---

## Solución de Problemas

### Error: "relation 'marcas' does not exist"
La tabla no fue creada. Ejecuta `01_crear_tabla.sql` en la base de datos `crud_tecsup`.

### Error: "function sp_buscar_marcas does not exist"
Los stored procedures no fueron creados. Ejecuta `02_procedimientos_almacenados.sql`.

### Error de conexión a la base de datos
Verifica que PostgreSQL esté corriendo y que las credenciales en `application.properties` sean correctas.

### Error de compatibilidad con springdoc-openapi
Si ves errores relacionados con springdoc, verifica la versión compatible en:
https://springdoc.org/#migrating-from-springdoc-v1
La versión `2.8.6` fue probada con Spring Boot 3.x. Para Spring Boot 4.x, actualiza a la última versión disponible en: https://mvnrepository.com/artifact/org.springdoc/springdoc-openapi-starter-webmvc-ui

---

## Autor

**Diego Paccotaype**
Desarrollado para el curso de Programación en Tecsup.
