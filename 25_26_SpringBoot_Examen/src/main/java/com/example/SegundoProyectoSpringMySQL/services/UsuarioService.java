package com.example.SegundoProyectoSpringMySQL.services;

import com.example.SegundoProyectoSpringMySQL.DTO.EjemplarRequest;
import com.example.SegundoProyectoSpringMySQL.DTO.UsuarioResponse;
import com.example.SegundoProyectoSpringMySQL.entities.Usuario;
import com.example.SegundoProyectoSpringMySQL.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    public UsuarioResponse obtenerUsuario(Authentication authentication){
        String email = authentication.getName();
        Usuario usuario = usuarioRepository
                .findByEmail(email)
                .orElseThrow(()-> new RuntimeException("El usuario con el email"+email+" no ha sido encontrado"));

        return new UsuarioResponse(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getApellidos(),
                usuario.getEmail(),
                usuario.getRoles()
        );

    }
}
