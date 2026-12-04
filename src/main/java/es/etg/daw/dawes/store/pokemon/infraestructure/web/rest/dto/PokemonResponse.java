package es.etg.daw.dawes.store.pokemon.infraestructure.web.rest.dto;

import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
    name = "PokemonResponse",
    description = "Representación de un Pokémon devuelta por la API de la tienda"
)
public record PokemonResponse(

    @Schema(
        description = "Identificador único del Pokémon.",
        example = "1",
        accessMode = Schema.AccessMode.READ_ONLY
    )
    int id,

    @Schema(
        description = "Nombre del Pokémon.",
        example = "Pikachu"
    )
    String nombre,

    @Schema(
        description = "Tipo elemental o categoría del Pokémon.",
        example = "Eléctrico"
    )
    String tipo,

    @Schema(
        description = "URL o ruta de la imagen asociada al Pokémon.",
        example = "https://cdn.ejemplo.es/pokemons/pikachu.png",
        nullable = true
    )
    String foto,

    @Schema(
        description = "Precio unitario del Pokémon en la tienda.",
        example = "29.99",
        minimum = "0",
        maximum = "100"
    )
    double precio,

    @Schema(
        description = "Fecha y hora de creación del registro del Pokémon.",
        example = "2026-12-04T18:30:00",
        accessMode = Schema.AccessMode.READ_ONLY
    )
    LocalDateTime createdAt

) {
}