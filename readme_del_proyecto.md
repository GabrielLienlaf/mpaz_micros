# Sistema de Gestión de Pañol — Arquitectura de Microservicios (`mpaz_panolv2`)

Backend distribuido compuesto por **5 microservicios independientes** desarrollados en **Spring Boot**, diseñados para gestionar usuarios, categorías de equipos, inventario de equipos, solicitudes (tickets) y el detalle de cada solicitud.

Cada microservicio cuenta con su propia instancia aislada de **PostgreSQL** ejecutándose en contenedores **Docker**, y la comunicación entre servicios se realiza de forma síncrona mediante **HTTP/REST** utilizando **Spring WebClient**. Además, todos los servicios escuchan en `0.0.0.0`, dejándolos listos para ser consumidos desde aplicaciones móviles (Android) o clientes externos.

---

## Tecnologías Utilizadas

* **Lenguaje:** Java 21
* **Framework:** Spring Boot 4.1.2
* **Persistencia:** Spring Data JPA / Hibernate
* **Comunicación entre servicios:** Spring WebFlux (`WebClient`)
* **Base de datos:** PostgreSQL 18 (`postgres:18-alpine`)
* **Contenedores:** Docker & Docker Compose
* **Gestor de dependencias:** Maven (con Maven Wrapper `mvnw`)
* **Pruebas de API:** Postman

---

## Arquitectura y Mapa de Servicios

Cada microservicio administra su propia base de datos siguiendo el patrón *Database per Service*, con puertos dedicados para evitar colisiones:

| Microservicio | Nombre de App | Puerto API | Contenedor Docker | Puerto BD (Host → Contenedor) | Base de Datos | Se comunica con |
| :--- | :--- | :---: | :--- | :---: | :--- | :--- |
| **`usuario`** | `usuario-service` | `8080` | `postgres_usuario` | `5434 → 5432` | `usuario_db` | — *(Independiente)* |
| **`solicitudTicket`** | `solicitud-service` | `8081` | `postgres_solicitud` | `5435 → 5432` | `solicitud_db` | `usuario` (`8080`) |
| **`equipo`** | `equipo-service` | `8082` | `postgres_equipo` | `5436 → 5432` | `equipo_db` | `categoriaE` (`8084`) |
| **`detalleSolicitud`** | `detalle-service` | `8083` | `postgres_detalle` | `5437 → 5432` | `detalle_db` | `equipo` (`8082`), `solicitudTicket` (`8081`) |
| **`categoriaE`** | `categoriaE-service` | `8084` | `postgres_categoriaE` | `5438 → 5432` | `categoriaE_db` | — *(Independiente)* |

### Flujo de Comunicación (`WebClient`)

```text
[ categoriaE :8084 ] <─────── [ equipo :8082 ] <───────┐
                                                       ├── [ detalleSolicitud :8083 ]
[ usuario :8080 ]    <─────── [ solicitudTicket :8081 ]┘
```

* **`equipo`** consulta a `categoriaE` (`GET /api/v1/categoria/{id}`) para validar la categoría asociada.
* **`solicitudTicket`** consulta a `usuario` (`GET /api/v1/usuario/{id}`) para validar al solicitante.
* **`detalleSolicitud`** consulta a `equipo` (`GET /api/v1/equipo/{id}`) y a `solicitudTicket` (`GET /api/v1/solicitud/{id}`) para vincular los equipos solicitados a cada ticket.

---

## Estructura del Repositorio

```text
mpaz_panolv2/
├── categoriaE/          # Gestión de categorías de equipos (puerto 8084)
│   ├── docker-compose.yml
│   ├── pom.xml
│   └── src/
├── detalleSolicitud/    # Detalle de equipos por solicitud (puerto 8083)
│   ├── docker-compose.yml
│   ├── pom.xml
│   └── src/
├── equipo/              # Inventario y stock de equipos (puerto 8082)
│   ├── docker-compose.yml
│   ├── pom.xml
│   └── src/
├── solicitudTicket/     # Tickets de solicitud de préstamo (puerto 8081)
│   ├── docker-compose.yml
│   ├── pom.xml
│   └── src/
└── usuario/             # Gestión de usuarios y roles (puerto 8080)
    ├── docker-compose.yml
    ├── pom.xml
    └── src/
```

---

## Requisitos Previos

* **Java JDK 21** instalado y configurado en el `PATH`.
* **Docker Desktop** instalado y en ejecución (**Engine running**).
* **Git** y un IDE compatible (VS Code con Extension Pack for Java o IntelliJ IDEA).
* **Postman** (o similar) para probar los endpoints REST.

---

## Instalación y Ejecución Local

### 1. Clonar el repositorio

```bash
git clone https://github.com/GabrielLienlaf/mpaz_micros.git
cd mpaz_micros
```

### 2. Levantar las 5 bases de datos en Docker

Desde la raíz del proyecto, levanta el contenedor PostgreSQL de cada microservicio:

**En PowerShell (Windows):**
```powershell
cd usuario; docker compose up -d; cd ..
cd solicitudTicket; docker compose up -d; cd ..
cd equipo; docker compose up -d; cd ..
cd detalleSolicitud; docker compose up -d; cd ..
cd categoriaE; docker compose up -d; cd ..
```

Verifica que los 5 contenedores estén activos y con sus puertos publicados (`5434` a `5438`):
```powershell
docker ps
```

### 3. Iniciar los microservicios

Inicia cada microservicio en una terminal separada (o directamente desde el botón **Run** en VS Code sobre cada clase `*Application.java`):

```powershell
# Terminal 1 - Usuario (8080)
cd usuario && .\mvnw spring-boot:run

# Terminal 2 - Solicitud Ticket (8081)
cd solicitudTicket && .\mvnw spring-boot:run

# Terminal 3 - Equipo (8082)
cd equipo && .\mvnw spring-boot:run

# Terminal 4 - Detalle Solicitud (8083)
cd detalleSolicitud && .\mvnw spring-boot:run

# Terminal 5 - Categoría Equipo (8084)
cd categoriaE && .\mvnw spring-boot:run
```

> **Nota:** Las credenciales por defecto en `application.yaml` (`DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER=postgres`, `DB_PASSWORD=postgres`) pueden sobreescribirse mediante variables de entorno sin modificar el código.

---

## Pruebas de Endpoints (Postman)

Para comprobar tanto la persistencia en Docker como la comunicación entre microservicios, envía las peticiones `POST` (`Body -> raw -> JSON`) en el siguiente orden con los 5 servicios encendidos:

### 1. Crear Usuario (`POST http://localhost:8080/api/v1/usuario`)
```json
{
  "rut": "12345678-9",
  "nombre": "Carlos",
  "apellido": "Mendoza",
  "correo": "carlos.mendoza@mpaz.cl",
  "cargo": "Docente",
  "rol": "SOLICITANTE"
}
```

### 2. Crear Categoría (`POST http://localhost:8084/api/v1/categoria`)
```json
{
  "nombre": "Proyectores",
  "descripcion": "Equipos de proyeccion audiovisual para salas"
}
```

### 3. Crear Equipo (`POST http://localhost:8082/api/v1/equipo`)
*Valida la existencia de `categoria_id` contra `categoriaE` (`8084`).*
```json
{
  "nombre": "Proyector Epson PowerLite",
  "categoria_id": 1,
  "marca": "Epson",
  "modelo": "PowerLite X49",
  "stockTotal": 5,
  "estado": "DISPONIBLE"
}
```

### 4. Crear Solicitud (`POST http://localhost:8081/api/v1/solicitud`)
*Valida la existencia de `usuario_id` contra `usuario` (`8080`).*
```json
{
  "usuario_id": 1,
  "salaUtilizacion": "Laboratorio 302",
  "fechaPlanificada": "2026-11-20",
  "estadoTicket": "PENDIENTE",
  "fechaCreacion": "2026-11-19",
  "comentario_gestion": "Solicitud de prueba para clase"
}
```

### 5. Crear Detalle de Solicitud (`POST http://localhost:8083/...`)
*Una vez creados el equipo (`id: 1`) y la solicitud (`id: 1`), registra el detalle correspondiente en `detalleSolicitud` (`8083`) para validar la comunicación hacia ambos microservicios.*

---

## Verificación de Datos en Docker y Tests

* **Ejecutar pruebas de contexto:** cada microservicio incluye su clase `*ApplicationTests.java` (`5/5` verificadas con la base de datos activa).
* **Inspeccionar registros directo en PostgreSQL desde terminal:**
  ```powershell
  docker exec postgres_usuario psql -U postgres -d usuario_db -c "SELECT * FROM usuario;"
  ```
* **Conexión visual con pgAdmin 4:** registrar cada servidor apuntando a `localhost` con el puerto correspondiente (`5434` a `5438`) y credenciales `postgres` / `postgres`.

---

## Autor

* **Gabriel Lienlaf** — [GitHub](https://github.com/GabrielLienlaf/mpaz_micros)