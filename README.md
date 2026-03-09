# ForoHub API

API REST para gestion de un foro academico: autenticacion con JWT, gestion de topicos, respuestas, usuarios y cursos.

## Stack

- Java 25
- Spring Boot 4
- Spring Web MVC
- Spring Data JPA
- Spring Security
- JWT (Auth0 `java-jwt`)
- Flyway
- MySQL
- OpenAPI/Swagger UI (`springdoc`)
- Maven

## Que hace el proyecto

- Login con JWT en `POST /login`
- CRUD de topicos
- CRUD de respuestas
- CRUD de cursos
- CRUD de usuarios (admin) + autoconsulta del usuario autenticado
- Paginacion en endpoints de listado
- Autorizacion por roles (`ESTUDIANTE`, `MODERADOR`, `ADMINISTRADOR`)

## Requisitos

- JDK 25
- MySQL 8+
- Maven Wrapper (`mvnw` / `mvnw.cmd`)

## Configuracion

Archivo: `src/main/resources/application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost/foro_hub?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=TU_PASSWORD
jwt.secret=TU_SECRET_JWT
jwt.expiration=3600000
springdoc.api-docs.path=/v3/api-docs
springdoc.swagger-ui.path=/swagger-ui.html
```

Notas:
- `createDatabaseIfNotExist=true` crea la BD si no existe.
- Flyway ejecuta migraciones automaticamente al iniciar.

## Ejecutar

```powershell
.\mvnw.cmd spring-boot:run
```

Compilar:

```powershell
.\mvnw.cmd -DskipTests compile
```

## Swagger UI

- UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`

En Swagger usa **Authorize** con:

```text
Bearer <tu_token_jwt>
```

## Autenticacion

### Login

- Metodo: `POST`
- Ruta: `/login`

Body:

```json
{
  "email": "demo@forohub.com",
  "contrasena": "123456"
}
```

Respuesta esperada:

```json
{
  "token": "<jwt>",
  "tipo": "Bearer"
}
```

Luego enviar header en rutas protegidas:

```text
Authorization: Bearer <jwt>
```

## Resumen de endpoints

### Topicos

- `GET /topicos?page=0&size=10&sort=fechaCreacion,asc` (autenticado)
- `GET /topicos/{id}` (autenticado)
- `POST /topicos` (`ESTUDIANTE|MODERADOR|ADMINISTRADOR`)
- `PUT /topicos/{id}` (`MODERADOR|ADMINISTRADOR`)
- `DELETE /topicos/{id}` (`ADMINISTRADOR`)

### Respuestas

- `GET /respuestas?page=0&size=10&sort=fechaCreacion,asc` (autenticado)
- `GET /respuestas/{id}` (autenticado)
- `POST /respuestas` (`ESTUDIANTE|MODERADOR|ADMINISTRADOR`)
- `PUT /respuestas/{id}` (`MODERADOR|ADMINISTRADOR`)
- `DELETE /respuestas/{id}` (`ADMINISTRADOR`)

### Cursos

- `GET /cursos?page=0&size=10&sort=nombre,asc` (autenticado)
- `GET /cursos/{id}` (autenticado)
- `POST /cursos` (`ADMINISTRADOR`)
- `PUT /cursos/{id}` (`ADMINISTRADOR`)
- `DELETE /cursos/{id}` (`ADMINISTRADOR`)

### Usuarios

- `GET /usuarios?page=0&size=10&sort=nombre,asc` (`ADMINISTRADOR`)
- `GET /usuarios/yo` (autenticado)
- `GET /usuarios/{id}` (`ADMINISTRADOR`)
- `POST /usuarios` (`ADMINISTRADOR`)
- `PUT /usuarios/{id}` (`ADMINISTRADOR`)
- `DELETE /usuarios/{id}` (`ADMINISTRADOR`)

## Ejemplos de peticiones

### Crear topico

```json
{
  "titulo": "Error con Spring Boot",
  "mensaje": "No levanta la aplicacion",
  "nombreCurso": "Spring Boot"
}
```

### Crear respuesta

```json
{
  "mensaje": "Revisa tu application.properties",
  "topicoId": 1,
  "autorId": 1,
  "solucion": false
}
```

### Crear curso

```json
{
  "nombre": "Docker y Kubernetes",
  "categoria": "DevOps"
}
```

### Crear usuario

```json
{
  "nombre": "Juan Perez",
  "correoElectronico": "juan.perez@correo.com",
  "contrasena": "123456"
}
```

## Estructura del proyecto

```text
src/main/java/com/aluracursos/forohub/
  auth/       # login, jwt service, filtro jwt, user details
  config/     # security, openapi, exception handler
  topico/     # entidad, repo, service, controller, dto
  respuesta/  # entidad, repo, service, controller, dto
  curso/      # entidad, repo, service, controller, dto
  usuario/    # entidad, repo, service, controller, dto
  perfil/     # entidad y repositorio de perfiles/roles

src/main/resources/
  application.properties
  db/migration/ # Flyway
```

## Datos de prueba

Las migraciones incluyen datos semilla para poder probar rapidamente login y endpoints desde Swagger/Postman.

## Estado actual

- API funcional con JWT
- Permisos por rol activos
- Documentacion Swagger activa
- Endpoints de listado paginados

