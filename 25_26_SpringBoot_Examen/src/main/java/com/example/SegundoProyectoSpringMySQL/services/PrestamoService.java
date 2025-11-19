package com.example.SegundoProyectoSpringMySQL.services;

import com.example.SegundoProyectoSpringMySQL.DTO.PrestamoRequest;
import com.example.SegundoProyectoSpringMySQL.DTO.UsuarioResponse;
import com.example.SegundoProyectoSpringMySQL.entities.Ejemplar;
import com.example.SegundoProyectoSpringMySQL.entities.Prestamo;
import com.example.SegundoProyectoSpringMySQL.entities.Usuario;
import com.example.SegundoProyectoSpringMySQL.repositories.EjemplarRepository;
import com.example.SegundoProyectoSpringMySQL.repositories.PrestamoRepository;
import com.example.SegundoProyectoSpringMySQL.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PrestamoService {
    private final PrestamoRepository prestamoRepository;
    private final UsuarioRepository usuarioRepository;
    private final EjemplarRepository ejemplarRepository;

    public List<Prestamo> obtenerTodosPrestamos(){
        return prestamoRepository.findAll();
    }

    public List<Prestamo> obtenerNoDevueltos(){
        if(ejemplarRepository.findByEstado(Ejemplar.EstadoEjemplar.PRESTADO)){
            return prestamoRepository.findAll();
        }
        return null;
    }

    public ResponseEntity<Prestamo> crearPrestamo(PrestamoRequest prestamoRequest){
        Usuario usuario = usuarioRepository
                .findById(prestamoRequest.usuarioId())
                .orElseThrow(()-> new RuntimeException("Usuario no encontrado"));

        Ejemplar ejemplar = ejemplarRepository
                .findById(prestamoRequest.ejemplarId())
                .orElseThrow(()-> new RuntimeException("Ejemplar no encontrado"));
        if(ejemplar.getEstado().equals(Ejemplar.EstadoEjemplar.PRESTADO)){
            return ResponseEntity.notFound().build();
        }
        ejemplar.setEstado(Ejemplar.EstadoEjemplar.PRESTADO);
        Prestamo prestamo =
                Prestamo.builder()
                        .usuario(usuario)
                        .ejemplar(ejemplar)
                        .build();
        return ResponseEntity.ok(prestamoRepository.save(prestamo));
    }

}
