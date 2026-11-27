![Pokemon Store](doc/img/banner.jpg)


**Pokémon Store** es una aplicación desarrollada como proyecto de la asignatura de Desarrollo Web en Entorno Servidor, del segundo curso del Ciclo Formativo de Grado Superior de Desarrollo de Aplicaciones Web (DAW).

El proyecto pone en práctica los conocimientos adquiridos durante el curso: el desarrollo de una aplicación con Spring Boot, la arquitectura de software y la organización del código.

**Versión:** 1.0.0

### Integrantes

- David Crisbasianu Petronga
- Álvaro Cabrejas Ormeño
- Samuel Alonso Álvarez

---

## Sobre el proyecto

Pokémon Store está organizada mediante **Clean Architecture** y **Vertical Slicing**.

El código se divide en dos slices:

- **`pokemon`:** agrupa los elementos relacionados con la gestión de los Pokémon.
- **`common`:** contiene los elementos compartidos por las diferentes partes de la aplicación.

Esta organización permite desarrollar el proyecto de forma progresiva, incorporando nuevas funcionalidades sin modificar el código existente.

## Funcionalidades

La aplicación permite gestionar un catálogo de Pokémon mediante los cuatro métodos HTTP:

| Método HTTP | Ruta | Operación |
|---|---|---|
| GET | `/pokemons` | Consultar todos los Pokémon |
| POST | `/pokemons` | Crear un Pokémon |
| PUT | `/pokemons/{id}` | Modificar un Pokémon |
| DELETE | `/pokemons/{id}` | Eliminar un Pokémon |

Además, incluye:

- **Validación de datos** en la creación y modificación, con una validación personalizada para el nombre.

- **Manejo global de errores**, que devuelve el código HTTP adecuado en cada caso (400, 404 y 500).

## Ejecución rápida

Requisitos: Java 17 o superior y Maven.

```bash
mvn spring-boot:run
```

Una vez iniciada, la aplicación está disponible en `http://localhost:8080/pokemons`.

Más detalles en Ejecución y pruebas y en el Manual de usuario.

## Documentación

La carpeta [`doc/`](doc/) recoge la documentación del proyecto, donde se explica su contexto, diseño, arquitectura, implementación y otros aspectos relacionados con el desarrollo.

| Apartado | Documento |
|---|---|
| Contexto de la aplicación | [01 - Contexto](doc/01-contexto.md) |
| Diseño | [02 - Diseño](doc/02-diseno.md) |
| Implementación | [03 - Implementación](doc/03-implementacion.md) |
| Ejecución y pruebas | [04 - Ejecución y pruebas](doc/04-ejecucion-y-pruebas.md) |
| Herramientas y versiones | [05 - Herramientas y versiones](doc/05-herramientas-y-versiones.md) |
| Elementos destacables | [06 - Elementos destacables](doc/06-elementos-destacables.md) |
| Manual de usuario | [07 - Manual de usuario](doc/07-manual-de-usuario.md) |
| Conclusiones | [08 - Conclusiones](doc/08-conclusiones.md) |
| Referencias y bibliografía | [09 - Referencias y bibliografía](doc/09-referencias-y-bibliografia.md) |