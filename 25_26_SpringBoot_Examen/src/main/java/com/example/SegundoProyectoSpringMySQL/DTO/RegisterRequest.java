package com.example.SegundoProyectoSpringMySQL.DTO;


import jakarta.validation.constraints.*;

public record RegisterRequest(
        @Email
        @NotBlank
        @NotNull(message = "El correo es obligatorio")
        String email,

        @Size(min = 4,message = "La contraseña tiene que ser de un minimo de 4 caracteres")
        String password,

       @NotNull(message = "Es obligatorio verificar su contraseña")
       @NotBlank
       @Size(min = 4)
       String password2,

       @NotBlank
        @NotNull(message = "El nombre obligatorio")
        String nombre,

        @NotBlank
        @NotNull(message = "Los apellidos son obligatorios")
        String apellidos
) {}