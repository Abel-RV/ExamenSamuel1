package com.example.SegundoProyectoSpringMySQL.DTO;

import com.example.SegundoProyectoSpringMySQL.entities.Ejemplar;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.CreationTimestamp;

import java.io.Serializable;
import java.time.LocalDate;


public record PrestamoRequest(
        @NotBlank
        @NotNull
        Long usuarioId,

        @NotNull
        @NotBlank
        Long ejemplarId) {
}