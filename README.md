# Rincón Sur

**Aplicación móvil para la gestión de movimientos de visitantes de un centro comercial.**

## Descripción

Rincón Sur es una aplicación Android desarrollada para registrar, consultar y administrar los movimientos de entrada y salida de visitantes de un centro comercial.

El proyecto permite gestionar información de los visitantes, almacenar movimientos localmente y comunicarse con un backend propio para administrar los registros.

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
- Operaciones CRUD para la gestión de movimientos.
- Consulta de información desde una API externa.

## Tecnologías utilizadas

### Aplicación móvil
- Kotlin
- Android Studio
- Jetpack Compose
- Material Design 3
- Room Database
- ViewModel
- Retrofit
- Gson

### Backend
- Java
- Spring Boot
- Spring Data JPA
- Maven
- MySQL

### Control de versiones
- Git
- GitHub

## Arquitectura y almacenamiento

La aplicación utiliza Room Database para almacenar localmente los movimientos registrados.

Además, se conecta con un backend desarrollado en Spring Boot mediante Retrofit. Este backend permite realizar operaciones de creación, consulta, actualización y eliminación de movimientos, almacenando la información en una base de datos MySQL.

## Repositorios

**Repositorio de la aplicación Android:**

https://github.com/Evelyn472/RinconSur

**Repositorio del backend:**

https://github.com/Evelyn472/backend-rincon-sur

## Backend y base de datos

- Framework: Spring Boot.
- Base de datos: MySQL.
- Nombre de la base de datos: `rincon_sur_backend`.
- Puerto: `3306`.
- Puerto del backend: `8080`.

### URL de conexión

Para ejecutar la aplicación desde un emulador Android, se utiliza:

`http://10.0.2.2:8080/`

Esta dirección permite que el emulador se comunique con el backend ejecutado en el computador anfitrión.

## Endpoints del backend

Base URL: `http://10.0.2.2:808
