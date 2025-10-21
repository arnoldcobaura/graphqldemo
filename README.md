# Demo de GraphQL con Spring Boot

Este proyecto es una demostración de cómo implementar una API GraphQL utilizando Spring Boot. La aplicación proporciona una API simple para consultar información de usuarios.

## Requisitos previos

- Java 17 o superior
- Maven 3.6.0 o superior

## Estructura del proyecto

- `User.java`: Modelo de datos para representar un usuario
- `UserService.java`: Servicio que proporciona acceso a los datos de usuarios
- `UserGraphQLController.java`: Controlador GraphQL que define los resolvers para las consultas
- `schema.graphqls`: Esquema GraphQL que define los tipos y consultas disponibles

## Cómo ejecutar

1. Clona este repositorio
2. Navega al directorio del proyecto
3. Ejecuta el siguiente comando:

```bash
mvn spring-boot:run
```

La aplicación estará disponible en `http://localhost:8080/graphql`

## Consultas disponibles

### Obtener todos los usuarios

```graphql
query {
  users {
    id
    name
    email
  }
}
```

### Obtener un usuario por ID

```graphql
query {
  user(id: 1) {
    id
    name
    email
  }
}
```

## Tecnologías utilizadas

- Spring Boot 3.4.10
- Spring for GraphQL
- Java 17
