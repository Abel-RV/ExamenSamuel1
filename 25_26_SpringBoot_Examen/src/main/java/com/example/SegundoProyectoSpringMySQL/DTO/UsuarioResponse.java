package com.example.SegundoProyectoSpringMySQL.DTO;

public record UsuarioResponse(
        Long id,
        String nombre,
        String apellidos,
        String email,
        String roles
) {}
