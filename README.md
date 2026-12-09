# Bank Microservices
Dos microservicios Spring Boot para la gestión de clientes, cuentas y movimientos bancarios, comunicados de forma asíncrona mediante RabbitMQ.

## Stack
Java 21 · Spring Boot 4.1 · Spring Data JPA / Hibernate · PostgreSQL 18 · Flyway · RabbitMQ 4.3 · springdoc-openapi · JUnit 5 · Testcontainers · Docker Compose

| Servicio          | Puerto | Base de datos      | servicios |
|---|---|---|---|
| customer-service  | 8081   | customer_db (5433) | Personas y clientes ("/api/clientes") |
| account-service   | 8082   | account_db (5434)  |  Cuentas, movimientos y reportes ("/api/cuentas", "/api/movimientos", "/api/reportes") |


## Ejecución

Docker:

```bash
docker compose up -d --build
```

Levanta las dos bases, RabbitMQ y los dos servicios. Las migraciones Flyway crean el esquema al arrancar.

| | |
|---|---|
| Swagger clientes     | http://localhost:8081/swagger-ui.html |
| Swagger cuentas      | http://localhost:8082/swagger-ui.html |
| RabbitMQ             | http://localhost:15672 (bank / bank) |
| Health               | http://localhost:8081/actuator/health, http://localhost:8082/actuator/health |

Desde el IDE: levantar solo la infraestructura con `docker compose up -d customer-db account-db rabbitmq` y ejecutar cada aplicación.

### Tests

```bash
cd customer-service && ./mvnw test
cd account-service && ./mvnw test
```

Los tests de integración con Testcontainers

| Test                         | Tipo |
|---|---|
| "CustomerTest"               | Unitario de la entidad Cliente |
| "CustomerApiIntegrationTest" | Integración HTTP + PostgreSQL  (Testcontainers) |
| "AccountTest"                | Unitario de reglas de saldo, movimientos y reversos |

## Entregables

- BaseDatos.sql: esquema de ambas bases.
- postman_collection.json:  Ejecutar con; "Run collection".

## Arquitectura

Cada servicio sigue arquitectura hexagonal:

```
domain/          modelo, excepciones y puertos (sin dependencias de Spring ni JPA)
application/     casos de uso (transacciones)
infrastructure/  adaptadores: web (REST), persistence (JPA), messaging (RabbitMQ), config
```

El modelo de dominio está separado de las entidades JPA y se traduce con mappers. Las reglas de negocio (saldo, validaciones, reversos) viven en el dominio y se prueban sin levantar Spring.

### Comunicación asíncrona

```
customer-service ─(customer.created , updated , deactivated) exchange customer.events (topic)
                                                                        │ customer.*
                                                                        V
                                                 queue account.customer-events ──> account-service
                                                        │ (3 reintentos)
                                                        V
                                                 account.customer-events.dlq
```

- "customer-service" publica el evento después del commit @TransactionalEventListener(AFTER_COMMIT).
- "account-service" mantiene una réplica local mínima del cliente ("customer_reference": id, nombre, estado). Así valida y reporta sin consultar otro servicio ni compartir base de datos.
- El consumidor es idempotente y tolera eventos desordenados: solo aplica un evento si es más reciente que la copia local.
- Los mensajes que fallan tras los reintentos van a una dead letter queue.

## API

### Clientes "/api/clientes"

| Método | Ruta | Descripción |
|---|---|---|
| POST   | "/api/clientes"                | Crear (201) |
| GET    | "/api/clientes/{id}"           | Obtener |
| GET    | "/api/clientes?page=0&size=20" | Listar paginado (máx. 100) |
| PUT    | "/api/clientes/{id}"           | Reemplazar |
| PATCH  | "/api/clientes/{id}"           | Actualizar parcialmente |
| DELETE | "/api/clientes/{id}"           | Borrado lógico: "estado = false" (204) |

La contraseña se almacena con BCrypt y nunca se devuelve.

### Cuentas "/api/cuentas"

| Método      | Ruta                                           | Descripción |
|---|---|---|
| POST        | "/api/cuentas"                                 | Crear para un cliente activo |
| GET         | "/api/cuentas/{id}" , "/api/cuentas?page&size" | Obtener / listar |
| PUT , PATCH | "/api/cuentas/{id}"                            | Cambiar tipo y estado |

El número de cuenta y el saldo inicial son inmutables; el saldo solo cambia mediante movimientos.

### Movimientos "/api/movimientos"

| Método| Ruta                                                            | Descripción |
|---|---|---|
| POST  | "/api/movimientos"                                              | {"numeroCuenta","valor"}: valor positivo = depósito, negativo = retiro |
| GET   | "/api/movimientos/{id}" , "/api/movimientos?cuentaId&page&size" | Obtener / listar |
| PATCH | "/api/movimientos/{id}"                                         | {"reversado": true}: revierte el movimiento |

Un movimiento registrado no se edita: la actualización se resuelve con un movimiento compensatorio que deja trazabilidad (el original queda "reversado = true" y el nuevo referencia al original). Un movimiento solo puede revertirse una vez.

Si el retiro supera el saldo disponible la respuesta es 422 "Saldo no disponible".

### Reportes "/api/reportes"

```
GET /api/reportes?clienteId=1&fechaInicio=2026-02-01&fechaFin=2026-02-28
```

Estado de cuenta : por cada cuenta del cliente, saldo actual, totales de depósitos y retiros, y el detalle de movimientos (fecha, saldo inicial, movimiento, saldo disponible). Las fechas son inclusivas y se interpretan en la zona "America/Argentina/Buenos_Aires" (configurable con "REPORT_ZONE"). Rango máximo: 366 días.


## Decisiones de diseño

- Base de datos por servicio: sin claves foráneas entre servicios; la relación cliente-cuenta se mantiene por id con la réplica local alimentada por eventos (consistencia eventual).
- Concurrencia: bloqueo optimista con "@Version" en la cuenta. Dos operaciones simultáneas sobre la misma cuenta no pueden pisarse el saldo; la segunda recibe 409 y puede reintentar. Además la base garantiza "saldo >= 0" y un único reverso por movimiento.
- Montos: "BigDecimal" con "NUMERIC(15,2)"; se rechazan valores con más de dos decimales.
- "Fechas": se almacenan en UTC (TIMESTAMPTZ) y se convierten a la zona del negocio solo en el reporte.
- Paginación en todos los listados, con tamaño máximo para proteger el servicio.
- Configuración por variables de entorno con valores por defecto para desarrollo.
- Contenedores: imágenes multi-stage con JRE Alpine, usuario no root y healthcheck sobre los probes de Actuator.

## Mejoras posibles

- Patrón Outbox en "customer-service" para garantizar la publicación del evento ante una caída entre el commit y el envío.
- Reintento automático en servidor ante conflictos de concurrencia.
- Desactivar las cuentas de un cliente al recibir "customer.deactivated".
- Autenticación y autorización (OAuth2 / JWT) y API gateway.
- Observabilidad: trazas distribuidas y métricas.
