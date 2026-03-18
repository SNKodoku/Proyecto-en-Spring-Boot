# API REST - Usuarios

## Descripción
API desarrollada con Spring Boot que permite gestionar usuarios.

## Tecnologías
- Java
- Spring Boot
- JPA / Hibernate
- MySQL

## Endpoints

### Crear usuario
POST /usuarios

### Obtener todos
GET /usuarios

### Buscar por nombre
GET /usuarios/buscar?nombre=...

## Ejemplo JSON
{
  "nombre": "Johan",
  "email": "johan@mail.com"
}