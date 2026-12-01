# Rincón Sur

**Aplicación móvil para la gestión de movimientos de visitantes de un centro comercial.**

## Descripción

Rincón Sur es una aplicación Android desarrollada para registrar, consultar y administrar los movimientos de entrada y salida de visitantes de un centro comercial.

## Funcionalidades

- Inicio de sesión y registro de usuarios.
- Registro conjunto de entrada y salida.
- Selección de puertas de acceso y salida.
- Registro de sexo, rango de edad y tipo de flujo.
- Registro de cantidad de acompañantes.
- Consulta de movimientos registrados.
- Edición y eliminación de movimientos.
- Almacenamiento local de información mediante Room Database.
- Registro automático de fecha y hora.
- Comunicación con un backend propio mediante Retrofit.
- Consulta de información desde una API externa.

## Tecnologías utilizadas

- Kotlin
- Android Studio
- Jetpack Compose
- Material Design 3
- Room Database
- ViewModel
- Retrofit
- Gson
- Spring Boot
- Java
- MySQL
- Maven
- Git y GitHub

## Arquitectura y almacenamiento

La aplicación utiliza Room Database para almacenar localmente los movimientos.

Además, se conecta con un backend desarrollado en Spring Boot, que permite gestionar los movimientos mediante operaciones CRUD y almacenar la información en MySQL.

### Repositorio del backend

https://github.com/Evelyn472/backend-rincon-sur

### Base de datos

- Motor: MySQL
- Base de datos: `rincon_sur_backend`
- Puerto: `3306`

## Endpoints del backend

Base URL para el emulador Android:

`http://10.0.2.2:8080/`

| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/api/movimientos` | Obtener todos los movimientos |
| GET | `/api/movimientos/{id}` | Obtener un movimiento por ID |
| POST | `/api/movimientos` | Registrar un movimiento |
| PUT | `/api/movimientos/{id}` | Actualizar un movimiento |
| DELETE | `/api/movimientos/{
