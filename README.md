# TP Integrador · DAW1 — Sistema de Gestión de Eventos

**Alumno/a:** Choque Diaz, Diego Angel ·
**Materia:** Diseño de Aplicaciones Web I — Tecnicatura Universitaria en Desarrollo Web (UNdeC)  
**Enunciado elegido:** `eventos` (Enunciado 5: Eventos)

## Descripción

API REST desarrollada en Java 21 y Spring Boot para la gestión de eventos, registro de asistentes y control de reserva y venta de entradas. Utiliza Spring Data JPA, Bean Validation y base de datos relacional en memoria H2, con manejo centralizado de errores bajo el estándar RFC 7807 (`ProblemDetail`).

## Tecnologías

* Java 21
* Spring Boot 4 (Web, Data JPA, Validation)
* Base de datos H2 en memoria
* Maven

## Endpoints principales (`/api`)

### Eventos (`/api/eventos`)
* `POST /api/eventos` — Crea un nuevo evento (`201 Created` + header `Location`).
* `GET /api/eventos` — Lista todos los eventos (soporta filtro por nombre: `?nombre=rock`).
* `GET /api/eventos/{id}` — Obtiene un evento por ID.
* `PUT /api/eventos/{id}` — Actualiza los datos de un evento existente.
* `DELETE /api/eventos/{id}` — Elimina un evento (`204 No Content`), bloqueando el borrado (`409 Conflict`) si ya tiene entradas asociadas.
* `GET /api/eventos/{id}/entradas` — Lista todas las entradas emitidas para ese evento.

### Asistentes (`/api/asistentes`)
* `POST /api/asistentes` — Registra un nuevo asistente (`201 Created` + header `Location`).
* `GET /api/asistentes` — Lista todos los asistentes.
* `GET /api/asistentes/{id}` — Obtiene un asistente por ID.
* `PUT /api/asistentes/{id}` — Actualiza los datos de un asistente.
* `DELETE /api/asistentes/{id}` — Elimina un asistente (`204 No Content`), bloqueando el borrado (`409 Conflict`) si tiene entradas registradas.

### Entradas (`/api/entradas`)
* `POST /api/entradas` — Reserva una entrada para un evento y un asistente en estado inicial `RESERVADA`.
* `GET /api/entradas` — Lista todas las entradas.
* `GET /api/entradas/{id}` — Obtiene una entrada por ID.
* `PATCH /api/entradas/{id}/estado` — Cambia el estado de la entrada (`{"estado": "PAGADA" | "ANULADA" | "USADA"}`) respetando las transiciones permitidas (`RESERVADA` → `PAGADA` / `ANULADA`; `PAGADA` → `USADA` / `ANULADA`).

## Reglas de negocio implementadas

1. **Control de capacidad (`409 Conflict`):** No se permite emitir más entradas activas (no anuladas) que la capacidad máxima del evento. Las entradas anuladas liberan su cupo.
2. **Unicidad por asistente (`409 Conflict`):** Un asistente no puede tener dos entradas activas para el mismo evento.
3. **Integridad al eliminar (`409 Conflict`):** No se pueden borrar eventos ni asistentes que posean entradas vinculadas.
4. **Manejo estándar de errores:** Todas las respuestas de error (`400`, `404`, `409`) devuelven formato `ProblemDetail` con el detalle de campos inválidos en validaciones.

## Ejecución local

```bash
./mvnw spring-boot:run