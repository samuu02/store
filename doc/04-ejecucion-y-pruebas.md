# 4. Ejecución y pruebas

## 4.1. Ejecución de la aplicación

Actualmente ejecutamos Pokémon Store en local mediante Spring Boot.

Para iniciar la aplicación utilizamos Maven, que permite compilar el proyecto y ejecutar la aplicación con la configuración definida.

Una vez iniciada, podemos realizar peticiones y comprobar el comportamiento de las funcionalidades implementadas.

## 4.2. Pruebas manuales

Actualmente realizamos las pruebas de forma manual, ejecutando la aplicación con Spring Boot y accediendo a ella desde el navegador mediante `localhost`.

A través del navegador comprobamos las respuestas de la aplicación y verificamos que las funcionalidades implementadas se comportan correctamente.

Entre las operaciones que comprobamos se encuentran:

- Consulta de Pokémon.
- Creación de nuevos Pokémon.
- Modificación de Pokémon existentes.
- Eliminación de Pokémon.

También comprobamos el comportamiento de las validaciones y la respuesta de la aplicación ante situaciones de error.

## 4.3. Evidencias de ejecución

A continuación se recogen las capturas de las pruebas realizadas. Cada prueba indica la acción ejecutada, el resultado esperado y el resultado obtenido.

### P01. Arranque de la aplicación

- **Acción:** ejecutar `mvn spring-boot:run` en la carpeta del proyecto.
- **Resultado esperado:** la aplicación arranca sin errores en el puerto 8080.
- **Resultado obtenido:** Tomcat se inicia en el puerto 8080 y Spring Boot muestra el mensaje `Started StoreApplication`.

Para arrancar la aplicación, desde la carpeta raíz del proyecto:

```bash
mvn spring-boot:run
```

Una vez iniciada, la aplicación queda disponible en `http://localhost:8080`.

![P01 - Arranque de la aplicación](img/pruebas/P01-arranque.png)

### P02. Listado de Pokémon

- **Acción:** acceder desde el navegador a `http://localhost:8080/pokemons`.
- **Resultado esperado:** se muestra en formato JSON el listado de Pokémon almacenados.
- **Resultado obtenido:** se muestran los tres Pokémon de prueba (ids 0, 1 y 2) con su nombre, tipo, foto, precio y fecha de creación.

![P02 - Listado de Pokémon](img/pruebas/P02-listado.png)

### P03. Creación de un Pokémon

- **Acción:** rellenar el formulario `formulario-crear-pokemon.html` con nombre `Pikachu`, tipo Eléctrico, foto `pikachu.png` y precio 25, y pulsar "Crear Pokemon".
- **Resultado esperado:** el Pokémon se crea y se muestra una página con sus datos.
- **Resultado obtenido:** se crea el Pokémon con id 3 y se muestran su nombre, tipo, precio y fecha de creación.

![P03 - Creación de un Pokémon](img/pruebas/P03-crear.png)

### P04. El Pokémon creado aparece en el listado

- **Acción:** volver a acceder a `http://localhost:8080/pokemons` tras crear el Pokémon de la prueba P03.
- **Resultado esperado:** el nuevo Pokémon aparece en el listado junto a los existentes.
- **Resultado obtenido:** el listado muestra cuatro Pokémon, incluido Pikachu con id 3 y los datos introducidos en el formulario.

![P04 - Listado tras crear un Pokémon](img/pruebas/P04-listado-tras-crear.png)

### P05. Modificación de un Pokémon

- **Acción:** enviar una petición `PUT` a `http://localhost:8080/pokemons/3` con `curl`, cambiando la foto a `pikachu-nuevo.png` y el precio a 40.
- **Resultado esperado:** la aplicación responde con el código 200 y devuelve el Pokémon con los datos actualizados.
- **Resultado obtenido:** se recibe `HTTP/1.1 200` y el JSON de Pikachu con la nueva foto y el precio 40.0. El resto de datos, como el id y la fecha de creación, se mantienen.

```bash
curl -i -X PUT http://localhost:8080/pokemons/3 -H "Content-Type: application/json" -d '{"nombre":"Pikachu","tipo":"Eléctrico","foto":"pikachu-nuevo.png","precio":40}'
```

![P05 - Modificación de un Pokémon](img/pruebas/P05-modificar.png)

### P06. Eliminación de un Pokémon

- **Acción:** enviar una petición `DELETE` a `http://localhost:8080/pokemons/3` con `curl`.
- **Resultado esperado:** la aplicación responde con el código 204 (sin contenido), indicando que el Pokémon se ha eliminado.
- **Resultado obtenido:** se recibe `HTTP/1.1 204` sin cuerpo de respuesta.

```bash
curl -i -X DELETE http://localhost:8080/pokemons/3
```

![P06 - Eliminación de un Pokémon](img/pruebas/P06-borrar.png)

### P07. El Pokémon eliminado ya no aparece en el listado

- **Acción:** volver a acceder a `http://localhost:8080/pokemons` tras eliminar el Pokémon de la prueba P06.
- **Resultado esperado:** el Pokémon eliminado ya no aparece en el listado.
- **Resultado obtenido:** el listado muestra únicamente los tres Pokémon iniciales (ids 0, 1 y 2); Pikachu (id 3) ya no está.

![P07 - Listado tras eliminar un Pokémon](img/pruebas/P07-listado-tras-borrar.png)

### P08. Validaciones estándar

- **Acción:** enviar el formulario de creación con el nombre vacío, sin seleccionar tipo y con precio 150.
- **Resultado esperado:** la aplicación rechaza la petición con el código 400 y muestra un mensaje por cada dato incorrecto.
- **Resultado obtenido:** se recibe el código 400 y la página "Errores de validación" con los mensajes de tipo vacío, nombre vacío, nombre no válido y precio superior a 100. El nombre muestra dos errores porque incumple tanto `@NotBlank` como la validación personalizada `@NombradoPokemon`.

![P08 - Validaciones estándar](img/pruebas/P08-validaciones.png)

### P09. Validación personalizada del nombre

- **Acción:** enviar el formulario de creación con todos los datos correctos salvo el nombre, `Pika chu`, que contiene un espacio.
- **Resultado esperado:** la aplicación rechaza la petición con el código 400 y muestra únicamente el error de la validación personalizada `@NombradoPokemon`.
- **Resultado obtenido:** se recibe el código 400 y el mensaje "No se permiten blancos ni saltos de línea en el nombre del pokemon".

![P09 - Validación personalizada del nombre](img/pruebas/P09-validacion-personalizada.png)

### P10. Pokémon inexistente

- **Acción:** enviar una petición `DELETE` a `http://localhost:8080/pokemons/99`, un identificador que no existe.
- **Resultado esperado:** la aplicación responde con el código 404 y una página de error indicando que el Pokémon no se encuentra.
- **Resultado obtenido:** se recibe `HTTP/1.1 404` y la página de error con el título "Pokémon no encontrado" y el mensaje "pokemon con id 99 no se encuentra". La excepción `PokemonNotFoundException` la recoge su manejador específico y no el genérico.

```bash
curl -i -X DELETE http://localhost:8080/pokemons/99
```

![P10 - Pokémon inexistente](img/pruebas/P10-no-encontrado.png)

### P11. Error genérico

- **Acción:** enviar una petición `PUT` a `http://localhost:8080/pokemons/1` con un JSON mal formado.
- **Resultado esperado:** al no existir un manejador específico para este error, lo recoge el manejador genérico y devuelve el código 500.
- **Resultado obtenido:** se recibe `HTTP/1.1 500` y la página de error con el título "Error inesperado" y el mensaje "JSON parse error: Unexpected end-of-input within/between Object entries".

```bash
curl -i -X PUT http://localhost:8080/pokemons/1 -H "Content-Type: application/json" -d '{"nombre":'
```

![P11 - Error genérico](img/pruebas/P11-error-generico.png)

---

[← Anterior: Implementación](03-implementacion.md) | [Índice](../README.md) | [Siguiente: Herramientas y versiones →](05-herramientas-y-versiones.md)