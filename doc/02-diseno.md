# 2. Diseño

## 2.1. Arquitectura

Para desarrollar Pokémon Store estamos utilizando **Clean Architecture**, una arquitectura que nos permite separar las responsabilidades de la aplicación y organizar el código en diferentes capas.

El objetivo es mantener separada la lógica de negocio de los detalles relacionados con la infraestructura, facilitando así el mantenimiento y la evolución del proyecto.

Además, estamos utilizando **Vertical Slicing** para organizar el código según las funcionalidades de la aplicación.

Actualmente contamos con dos slices:

- **pokemon:** agrupa los componentes relacionados con la gestión de los Pokémon.
- **common:** contiene componentes compartidos que pueden utilizarse desde diferentes partes de la aplicación.

Esta combinación nos permite organizar el proyecto tanto por responsabilidades como por funcionalidades.

## 2.2. Organización del código

Dentro de los slices utilizamos una estructura basada en diferentes capas:

- **application:** contiene los elementos relacionados con la ejecución de los casos de uso y la lógica de aplicación.
- **domain:** agrupa los elementos propios del dominio, como modelos, errores y contratos de repositorios.
- **infraestructure:** contiene los elementos relacionados con la infraestructura, como configuración, base de datos, mappers, web, MVC y validaciones.

Esta separación permite que cada parte del proyecto tenga responsabilidades diferenciadas.

### 2.2.1. Gestión de los datos

Para trabajar con los datos de los Pokémon utilizamos actualmente una implementación simulada del repositorio denominada `PokemonRepositoryMockImpl`.

Esta implementación utiliza un `LinkedHashMap` para almacenar los Pokémon en memoria.

De esta forma podemos trabajar con las operaciones de gestión de Pokémon sin depender todavía de una base de datos real.


## 2.3. Gestión de errores y excepciones

Para gestionar los errores de la aplicación utilizamos un componente denominado `GlobalExceptionHandler`, encargado de centralizar el tratamiento de diferentes excepciones.

Actualmente contempla distintos casos:

- Errores de validación (`MethodArgumentNotValidException`), que devuelven el código 400.
- Pokémon no encontrado (`PokemonNotFoundException`), que devuelve el código 404.
- Excepciones de tipo `NullPointerException`, que devuelven el código 500.
- Excepciones genéricas sin un tratamiento más específico, que devuelven el código 500.

`PokemonNotFoundException` se lanza cuando se intenta modificar o eliminar un Pokémon con un identificador que no existe. Al tener su propio manejador, Spring lo utiliza en lugar del genérico, ya que siempre elige el manejador más específico para cada excepción.

Además, aplicamos validaciones sobre determinados datos de los Pokémon, como el nombre, el tipo y el precio.

## 2.4. Plan de pruebas

Las pruebas se realizan de forma manual, ejecutando la aplicación en local y utilizando el navegador (Firefox y sus herramientas de desarrollo) y el comando `curl` desde la terminal.

El plan incluye tanto casos en los que la aplicación debe funcionar correctamente como casos de error, para comprobar las validaciones y el manejo de excepciones.

| Id | Prueba | Herramienta | Resultado esperado |
|---|---|---|---|
| P01 | Arranque de la aplicación | Terminal | La aplicación arranca en el puerto 8080 |
| P02 | Listado de Pokémon | Navegador | Se muestran los Pokémon en JSON |
| P03 | Creación de un Pokémon | Formulario | Se crea el Pokémon y se muestran sus datos |
| P04 | Listado tras crear | Navegador | El nuevo Pokémon aparece en el listado |
| P05 | Modificación de un Pokémon | curl | Código 200 y datos actualizados |
| P06 | Eliminación de un Pokémon | curl | Código 204 |
| P07 | Listado tras eliminar | Navegador | El Pokémon eliminado no aparece |
| P08 | Validaciones estándar | Formulario | Código 400 y mensajes de error de cada campo |
| P09 | Validación personalizada del nombre | Formulario | Código 400 y mensaje de nombre no válido |
| P10 | Pokémon inexistente | curl | Código 404 y mensaje de Pokémon no encontrado |
| P11 | Error genérico | curl | Código 500 y página de error genérica |

Los resultados obtenidos y sus capturas se recogen en el apartado [4.3. Evidencias de ejecución](04-ejecucion-y-pruebas.md#43-evidencias-de-ejecución).

A medida que avancemos en el desarrollo, iremos ampliando las comprobaciones para cubrir las nuevas funcionalidades que incorporemos.

---

[← Anterior: Contexto](01-contexto.md) | [Índice](../README.md) | [Siguiente: Implementación →](03-implementacion.md)