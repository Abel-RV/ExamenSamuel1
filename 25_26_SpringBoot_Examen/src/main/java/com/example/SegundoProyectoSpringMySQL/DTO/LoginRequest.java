package com.example.SegundoProyectoSpringMySQL.DTO;


import jakarta.validation.constraints.*;

public record LoginRequest(
        @Email @NotBlank @NotNull(message = "El correo es obligatorio") String email,
        @NotBlank
        @Size(min = 4,message = "La contraseña tiene que ser de un minimo de 4 caracteres")
        @NotNull(message = "La contraseña es obligatoria") String password
) {

}