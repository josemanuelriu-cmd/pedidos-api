# Pedidos API

API REST para gestionar los clientes, productos y pedidos de un pequeño comercio, hecha con **Java 21** y **Spring Boot 4**.

Es un proyecto personal con el que aprendo Spring Boot viniendo de PHP y Laravel.

## Qué hace

- Alta, consulta, modificación y borrado de clientes y productos.
- Creación y consulta de pedidos con varias líneas.
- El servidor calcula el total y guarda en cada línea el precio del momento de la compra: si el producto cambia de precio, los pedidos anteriores no se alteran.
- Al crear un pedido se descuenta el stock. Todo ocurre en una transacción: si falta stock de un solo producto, no se guarda nada.
- No se pueden borrar clientes con pedidos ni productos ya vendidos.
- Valida los datos de entrada y responde con el código HTTP que corresponde a cada error.

## Tecnologías

| Para qué | Con qué |
|---|---|
| Lenguaje y framework | Java 21, Spring Boot 4 |
| Acceso a datos | Spring Data JPA (Hibernate) |
| Base de datos | MariaDB |
| Migraciones | Flyway |
| Validación | Jakarta Validation |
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

2. Copia `.env.example` como `.env` y pon tu contraseña:

   ```properties
   DB_PASSWORD=tu_contraseña
   ```

3. Arranca la aplicación desde la carpeta del proyecto:

   ```bash
   # Windows
   .\mvnw.cmd spring-boot:run

   # Linux y macOS
   sh mvnw spring-boot:run
   ```

La API queda en `http://localhost:8080`. Al arrancar, Flyway crea las tablas y añade unos clientes y productos de ejemplo.

## Rutas

| Método | Ruta | Qué hace |
|---|---|---|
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

El archivo [`peticiones.http`](peticiones.http) tiene ejemplos listos para enviar desde VS Code con la extensión REST Client.

### Ejemplo: crear un pedido

```http
POST /pedidos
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
| `404` | El cliente, producto o pedido no existe |
| `409` | Email o nombre repetido, falta de stock, o borrado de algo que tiene pedidos |

## Cómo está organizado

El código se agrupa por tema, no por tipo de clase:

```
src/main/java/com/josemanuelriu/pedidos/
├── cliente/
├── producto/
└── pedido/
```

En cada carpeta, el controlador atiende la petición, el servicio aplica las reglas de negocio y el repositorio accede a la base de datos. Las migraciones están en `src/main/resources/db/migration`.

## Tests

Estos no necesitan base de datos:

```bash
# Windows (PowerShell)
.\mvnw.cmd test "-Dtest=Pedido*Test"

# Linux y macOS
sh mvnw test "-Dtest=Pedido*Test"
```

Comprueban el cálculo del total, el control de stock y los códigos de respuesta de las rutas de pedidos. Para ejecutar todos los tests con `mvnw test`, hace falta la base de datos configurada.

## Próximos pasos

- [ ] Usuarios, inicio de sesión con JWT y roles
- [ ] Documentación de la API con OpenAPI (Swagger)
- [ ] Docker
