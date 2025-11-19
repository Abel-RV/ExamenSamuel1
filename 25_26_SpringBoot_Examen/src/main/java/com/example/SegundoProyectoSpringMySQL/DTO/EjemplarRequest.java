package com.example.SegundoProyectoSpringMySQL.DTO;

import com.example.SegundoProyectoSpringMySQL.entities.Ejemplar.EstadoEjemplar;

public record EjemplarRequest(
        String codigoEjemplar,
        EstadoEjemplar estado,
        Long libroId
) {}
