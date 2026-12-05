# Proyecto Base Implementando Clean Architecture

## Alcance implementado para CrediYa

La demostración del video construye un CRUD de usuarios: guardar, listar, consultar por número de identificación, editar y eliminar. Este microservicio implementa ese mismo flujo con los atributos del diagrama de CrediYa y asocia cada usuario a un rol.

### Historia de usuario

Como equipo del microservicio de autenticación de CrediYa, queremos registrar, listar, consultar, actualizar y eliminar usuarios por su documento de identidad, asignándoles un rol, para administrar las cuentas de la plataforma.

### Criterios de aceptación

1. Al crear un usuario se guardan los campos del diagrama y la respuesta incluye el usuario creado.
2. Se pueden listar los usuarios registrados.
3. Se puede consultar un usuario por documento de identidad; si no existe, la API responde `404`.
4. Se puede actualizar un usuario existente por documento, conservando su identificador y documento.
5. Se puede eliminar un usuario existente por documento.
6. Cada usuario referencia un rol existente.

### Datos

- **Usuario:** `idUsuario`, `nombre`, `apellido`, `email`, `documentoIdentidad`, `telefono`, `idRol` y `salarioBase`.
- **Rol:** `idRol`, `nombre` y `descripcion`.
- `usuario.id_rol` referencia `rol.id_rol`. Se inicializan los roles `CLIENTE` y `ADMIN` para desarrollo local.

### API REST

| Método | Ruta | Acción |
|---|---|---|
| `POST` | `/api/usuarios` | Crear un usuario |
| `GET` | `/api/usuarios` | Listar usuarios |
| `GET` | `/api/usuarios/{documentoIdentidad}` | Consultar por documento |
| `PUT` | `/api/usuarios/{documentoIdentidad}` | Actualizar por documento |
| `DELETE` | `/api/usuarios/{documentoIdentidad}` | Eliminar por documento |
| `GET` | `/api/roles` | Consultar roles disponibles |

Ejemplo para crear un usuario:

```json
{
  "nombre": "Ana",
  "apellido": "Gomez",
  "email": "ana@example.com",
  "documentoIdentidad": "1234567890",
  "telefono": "3001234567",
  "idRol": "CLIENTE",
  "salarioBase": 2500000.00
}
```

Para ejecutar las pruebas desde IntelliJ, ejecuta la tarea Gradle `test` del proyecto `crediya-autenticacion-ms`.

### Despliegue local con Docker

Desde la carpeta `crediya_autenticacion`, ejecuta:

```bash
docker compose up --build -d
docker compose ps
curl http://localhost:8082/actuator/health
```

Compose construye el JAR dentro de una etapa de compilación y ejecuta la aplicación como usuario sin privilegios. El contenedor publica el puerto `8082` del equipo como puerto `8080` del servicio y comprueba su salud mediante Actuator. La base H2 está en memoria, por lo que los datos de prueba se reinician al recrear el contenedor.

Para detenerlo: `docker compose down`.

---

## Antes de Iniciar

Empezaremos por explicar los diferentes componentes del proyectos y partiremos de los componentes externos, continuando con los componentes core de negocio (dominio) y por último el inicio y configuración de la aplicación.

Lee el artículo [Clean Architecture — Aislando los detalles](https://medium.com/bancolombia-tech/clean-architecture-aislando-los-detalles-4f9530f35d7a)

# Arquitectura

![Clean Architecture](https://miro.medium.com/max/1400/1*ZdlHz8B0-qu9Y-QO3AXR_w.png)

## Domain

Es el módulo más interno de la arquitectura, pertenece a la capa del dominio y encapsula la lógica y reglas del negocio mediante modelos y entidades del dominio.

## Usecases

Este módulo gradle perteneciente a la capa del dominio, implementa los casos de uso del sistema, define lógica de aplicación y reacciona a las invocaciones desde el módulo de entry points, orquestando los flujos hacia el módulo de entities.

## Infrastructure

### Helpers

En el apartado de helpers tendremos utilidades generales para los Driven Adapters y Entry Points.

Estas utilidades no están arraigadas a objetos concretos, se realiza el uso de generics para modelar comportamientos
genéricos de los diferentes objetos de persistencia que puedan existir, este tipo de implementaciones se realizan
basadas en el patrón de diseño [Unit of Work y Repository](https://medium.com/@krzychukosobudzki/repository-design-pattern-bc490b256006)

Estas clases no puede existir solas y debe heredarse su compartimiento en los **Driven Adapters**

### Driven Adapters

Los driven adapter representan implementaciones externas a nuestro sistema, como lo son conexiones a servicios rest,
soap, bases de datos, lectura de archivos planos, y en concreto cualquier origen y fuente de datos con la que debamos
interactuar.

### Entry Points

Los entry points representan los puntos de entrada de la aplicación o el inicio de los flujos de negocio.

## Application

Este módulo es el más externo de la arquitectura, es el encargado de ensamblar los distintos módulos, resolver las dependencias y crear los beans de los casos de use (UseCases) de forma automática, inyectando en éstos instancias concretas de las dependencias declaradas. Además inicia la aplicación (es el único módulo del proyecto donde encontraremos la función “public static void main(String[] args)”.

**Los beans de los casos de uso se disponibilizan automaticamente gracias a un '@ComponentScan' ubicado en esta capa.**
