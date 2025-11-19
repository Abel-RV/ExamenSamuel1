package com.example.SegundoProyectoSpringMySQL.services;

import com.example.SegundoProyectoSpringMySQL.DTO.LibroRequest;
import com.example.SegundoProyectoSpringMySQL.DTO.LibroResponse;
import com.example.SegundoProyectoSpringMySQL.entities.Libro;
import com.example.SegundoProyectoSpringMySQL.repositories.LibroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LibroService {

    private final LibroRepository libroRepository;

    public List<LibroResponse> findAll() {
        return libroRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public LibroResponse findById(Long id) {
        Libro libro = libroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado con id: " + id));
        return convertToResponse(libro);
    }

    public LibroResponse create(LibroRequest request) {
        Libro libro = Libro.builder()
                .autor(request.autor())
                .titulo(request.titulo())
                .fechaPublicacion(request.fechaPublicacion())
                .build();
        Libro savedLibro = libroRepository.save(libro);
        return convertToResponse(savedLibro);
    }

    public LibroResponse update(Long id, LibroRequest request) {
        Libro libro = libroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado con id: " + id));

        libro.setAutor(request.autor());
        libro.setTitulo(request.titulo());
        libro.setFechaPublicacion(request.fechaPublicacion());

        Libro updatedLibro = libroRepository.save(libro);
        return convertToResponse(updatedLibro);
    }

    public void delete(Long id) {
        if (!libroRepository.existsById(id)) {
            throw new RuntimeException("Libro no encontrado con id: " + id);
        }
        libroRepository.deleteById(id);
    }

    private LibroResponse convertToResponse(Libro libro) {
        return new LibroResponse(
                libro.getId(),
                libro.getAutor(),
                libro.getTitulo(),
                libro.getFechaPublicacion()
        );
    }
}
