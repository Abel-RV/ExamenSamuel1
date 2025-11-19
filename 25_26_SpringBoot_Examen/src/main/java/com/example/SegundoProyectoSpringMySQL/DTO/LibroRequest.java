package com.example.SegundoProyectoSpringMySQL.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record LibroRequest(
        @NotNull(message = "El autor del libro es obligatorio")
        @NotBlank(message = "El autor no puede estar en blanco")
        String autor,

        @NotBlank(message = "El titulo no puede estar en blanco")
        @NotNull(message = "El del libro es obligatorio")
        String titulo,

        @NotBlank(message = "La fecha de publicación no puede estar en blanco")
        @NotNull(message = "La fecha de publicación del libro obligatoris")
        LocalDate fechaPublicacion
) {}
