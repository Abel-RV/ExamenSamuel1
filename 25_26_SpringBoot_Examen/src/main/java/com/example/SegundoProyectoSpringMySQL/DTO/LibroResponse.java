package com.example.SegundoProyectoSpringMySQL.DTO;

import java.time.LocalDate;

public record LibroResponse(
        Long id,
        String autor,
        String titulo,
        LocalDate fechaPublicacion
) {}
