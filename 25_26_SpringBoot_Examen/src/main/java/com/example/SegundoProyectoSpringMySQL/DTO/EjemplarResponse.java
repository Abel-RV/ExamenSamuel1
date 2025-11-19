package com.example.SegundoProyectoSpringMySQL.DTO;

import com.example.SegundoProyectoSpringMySQL.entities.Ejemplar.EstadoEjemplar;

public record EjemplarResponse(
        Long id,
        String codigoEjemplar,
        EstadoEjemplar estado,
        Long libroId,
        String libroTitulo
) {}
