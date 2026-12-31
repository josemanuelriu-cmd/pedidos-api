# Pedidos API

API REST para gestionar los clientes, productos y pedidos de un pequeño comercio, hecha con **Java 21** y **Spring Boot 4**.

Es un proyecto personal con el que aprendo Spring Boot viniendo de PHP y Laravel.

## Qué hace

- Alta, consulta, modificación y borrado de clientes y productos.
- Creación y consulta de pedidos con varias líneas.
- El servidor calcula el total y guarda en cada línea el precio del momento de la compra: si el producto cambia de precio, los pedidos anteriores no se alteran.
- Al crear un pedido se descuenta el stock. Todo ocurre en una transacción: si falta stock de un solo producto, no se guarda nada.
- No se pueden borrar clientes con pedidos ni productos ya vendidos.
- Acceso con usuario y contraseña mediante un token JWT, con dos roles: administrador y empleado.
- Valida los datos de entrada y responde con el código HTTP que corresponde a cada error.

## Tecnologías

| Para qué | Con qué |
|---|---|
| Lenguaje y framework | Java 21, Spring Boot 4 |
| Acceso a datos | Spring Data JPA (Hibernate) |
| Base de datos | MariaDB |
| Migraciones | Flyway |
| Validación | Jakarta Validation |
| Seguridad | Spring Security, JWT, BCrypt |
| Documentación | OpenAPI y Swagger UI (springdoc) |
| Tests | JUnit, Mockito, MockMvc |
| Construcción | Maven (incluido con el proyecto) |

## Cómo arrancarlo

Necesitas **JDK 21** y **MariaDB**. Está probado con MariaDB 10.11.

1. Crea la base de datos y su usuario:

   ```sql
   CREATE DATABASE pedidos_api CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   CREATE USER 'pedidos'@'localhost' IDENTIFIED BY 'tu_contraseña';
   GRANT ALL PRIVILEGES ON pedidos_api.* TO 'pedidos'@'localhost';
   ```

2. Copia `.env.example` como `.env` y pon tus valores:

   | Clave | Qué es |
   |---|---|
   | `DB_PASSWORD` | La contraseña del usuario de la base de datos |
   | `ADMIN_EMAIL` y `ADMIN_PASSWORD` | El administrador que se crea en el primer arranque |
   | `JWT_SECRET` | La clave que firma los tokens: aleatoria y de 32 caracteres o más |

3. Arranca la aplicación desde la carpeta del proyecto:

   ```bash
   # Windows
   .\mvnw.cmd spring-boot:run

   # Linux y macOS
   sh mvnw spring-boot:run
   ```

La API queda en `http://localhost:8080`. Al arrancar, Flyway crea las tablas y añade unos clientes y productos de ejemplo. Si todavía no hay usuarios, se crea también el administrador.

## Acceso

Todas las rutas de la API, menos `/login`, piden un token. Se consigue con el email y la contraseña:

```http
POST /login
Content-Type: application/json

{ "email": "admin@example.com", "password": "tu_contraseña" }
```

La respuesta trae el token, que caduca al cabo de una hora:

```json
{ "token": "eyJhbGciOi..." }
```

En las demás peticiones se envía en una cabecera:

```http
GET /clientes
Authorization: Bearer eyJhbGciOi...
```

| | Administrador | Empleado |
|---|---|---|
| Consultar clientes, productos y pedidos | Sí | Sí |
| Crear pedidos | Sí | Sí |
| Crear, modificar y borrar clientes y productos | Sí | No |
| Crear usuarios | Sí | No |

## Documentación interactiva

Con la aplicación en marcha, abre `http://localhost:8080/swagger-ui.html`. Ahí están todas las rutas, con sus datos de entrada y de salida, y se pueden probar desde el navegador:

1. En `POST /login`, pulsa **Try it out**, escribe el email y la contraseña y pulsa **Execute**.
2. Copia el token de la respuesta, sin las comillas.
3. Pulsa **Authorize**, pega el token y confirma.

Desde ese momento, Swagger envía el token en todas las peticiones. La página se abre sin token. La descripción en formato OpenAPI está en `/v3/api-docs`.

![Página de Swagger con las rutas de productos](docs/swagger.jpg)

## Rutas

| Método | Ruta | Qué hace |
|---|---|---|
| `POST` | `/login` | Devuelve un token |
| `POST` | `/usuarios` | Crea un usuario con rol `ADMIN` o `EMPLEADO` |
| `GET` | `/clientes` | Lista los clientes |
| `GET` | `/clientes/{id}` | Muestra un cliente |
| `POST` | `/clientes` | Crea un cliente |
| `PUT` | `/clientes/{id}` | Modifica un cliente |
| `DELETE` | `/clientes/{id}` | Borra un cliente sin pedidos |
| `GET` | `/productos` | Lista los productos |
| `GET` | `/productos/{id}` | Muestra un producto |
| `POST` | `/productos` | Crea un producto |
| `PUT` | `/productos/{id}` | Modifica un producto |
| `DELETE` | `/productos/{id}` | Borra un producto que no esté en ningún pedido |
| `GET` | `/pedidos` | Lista los pedidos |
| `GET` | `/pedidos/{id}` | Muestra un pedido |
| `POST` | `/pedidos` | Crea un pedido |

El archivo [`peticiones.http`](peticiones.http) tiene ejemplos listos para enviar desde VS Code con la extensión REST Client. Lee las contraseñas del `.env`; para las peticiones de empleado, añade ahí `EMPLEADO_PASSWORD`.

### Ejemplo: crear un pedido

```http
POST /pedidos
Authorization: Bearer eyJhbGciOi...
Content-Type: application/json

{
  "clienteId": 1,
  "lineas": [
    { "productoId": 1, "cantidad": 2 },
    { "productoId": 3, "cantidad": 1 }
  ]
}
```

Respuesta `201 Created`, resumida:

```json
{
  "id": 1,
  "fecha": "2026-12-30T16:25:16",
  "cliente": { "id": 1, "nombre": "Juan Pérez" },
  "lineas": [
    { "producto": { "id": 1, "nombre": "Producto 1" }, "cantidad": 2, "precioUnitario": 19.99, "subtotal": 39.98 },
    { "producto": { "id": 3, "nombre": "Producto 3" }, "cantidad": 1, "precioUnitario": 9.99, "subtotal": 9.99 }
  ],
  "total": 49.97
}
```

### Errores

| Código | Cuándo |
|---|---|
| `400` | Los datos no son válidos |
| `401` | Falta el token, no es válido o ha caducado, o el email o la contraseña no son correctos |
| `403` | El usuario no tiene permiso |
| `404` | El cliente, producto o pedido no existe |
| `409` | Email o nombre repetido, falta de stock, o borrado de algo que tiene pedidos |

## Cómo está organizado

El código se agrupa por tema, no por tipo de clase:

```
src/main/java/com/josemanuelriu/pedidos/
├── cliente/
├── producto/
├── pedido/
├── usuario/
└── seguridad/
```

En cada carpeta, el controlador atiende la petición, el servicio aplica las reglas de negocio y el repositorio accede a la base de datos. Las migraciones están en `src/main/resources/db/migration`.

## Tests

Estos no necesitan base de datos:

```bash
# Windows (PowerShell)
.\mvnw.cmd test "-Dtest=Pedido*Test,Cliente*Test"

# Linux y macOS
sh mvnw test "-Dtest=Pedido*Test,Cliente*Test"
```

Comprueban el cálculo del total, el control de stock, los códigos de respuesta de las rutas de pedidos y los permisos de cada rol. Para ejecutar todos los tests con `mvnw test`, hace falta la base de datos configurada.

## Próximos pasos

- [ ] Docker
