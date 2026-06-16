# Wasap 3.0 - Microservicio de Mensajes

## Descripción

Microservicio encargado de la gestión y persistencia de mensajes dentro del proyecto Wasap 3.0. Permite consultar mensajes almacenados y registrar nuevos mensajes mediante una API REST.

## Tecnologías

* Java 17
* Spring Boot
* Spring Data JPA
* H2 Database
* Swagger/OpenAPI

## Requisitos

* Java 17
* Maven

## Ejecución

### Windows

```bash
mvnw.cmd spring-boot:run
```

### Linux

```bash
./mvnw spring-boot:run
```

## Endpoints

Base URL:

```text
http://localhost:8082/messages
```

### Obtener todos los mensajes

```http
GET /messages
```

### Crear un nuevo mensaje

```http
POST /messages
```

Ejemplo de Body:

```json
{
  "userId": 1,
  "text": "Hola desde la API"
}
```

## Persistencia

La aplicación utiliza Spring Data JPA y una base de datos H2 en memoria para almacenar los mensajes.

### Consola H2

```text
http://localhost:8082/h2-console
```

Configuración:

```text
JDBC URL: jdbc:h2:mem:messagesdb
User: sa
Password:
```

## Documentación Swagger

```text
http://localhost:8082/swagger-ui/index.html
```

## Pruebas

Ejecutar pruebas:

```bash
mvnw.cmd test
```

Generar reporte JaCoCo:

```bash
mvnw.cmd clean test
mvnw.cmd jacoco:report
```

Reporte generado en:

```text
target/site/jacoco/index.html
```

## Cobertura

Cobertura obtenida mediante JaCoCo: 70%.
