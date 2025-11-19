package com.example.SegundoProyectoSpringMySQL.services;

import com.example.SegundoProyectoSpringMySQL.DTO.EjemplarRequest;
import com.example.SegundoProyectoSpringMySQL.DTO.EjemplarResponse;
import com.example.SegundoProyectoSpringMySQL.entities.Ejemplar;
import com.example.SegundoProyectoSpringMySQL.entities.Libro;
import com.example.SegundoProyectoSpringMySQL.repositories.EjemplarRepository;
import com.example.SegundoProyectoSpringMySQL.repositories.LibroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EjemplarService {

    private final EjemplarRepository ejemplarRepository;
    private final LibroRepository libroRepository;

    public List<EjemplarResponse> findAll() {
        return ejemplarRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public EjemplarResponse findById(Long id) {
        Ejemplar ejemplar = ejemplarRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ejemplar no encontrado con id: " + id));
        return convertToResponse(ejemplar);
    }

    public EjemplarResponse create(EjemplarRequest request) {
        Libro libro = libroRepository.findById(request.libroId())
                .orElseThrow(() -> new RuntimeException("Libro no encontrado con id: " + request.libroId()));

        Ejemplar ejemplar = Ejemplar.builder()
                .codigoEjemplar(request.codigoEjemplar())
                .estado(request.estado())
                .libro(libro)
                .build();

        Ejemplar savedEjemplar = ejemplarRepository.save(ejemplar);
        return convertToResponse(savedEjemplar);
    }

    public EjemplarResponse update(Long id, EjemplarRequest request) {
        Ejemplar ejemplar = ejemplarRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ejemplar no encontrado con id: " + id));

        Libro libro = libroRepository.findById(request.libroId())
                .orElseThrow(() -> new RuntimeException("Libro no encontrado con id: " + request.libroId()));

        ejemplar.setCodigoEjemplar(request.codigoEjemplar());
        ejemplar.setEstado(request.estado());
        ejemplar.setLibro(libro);

        Ejemplar updatedEjemplar = ejemplarRepository.save(ejemplar);
        return convertToResponse(updatedEjemplar);
    }

    public void delete(Long id) {
        if (!ejemplarRepository.existsById(id)) {
            throw new RuntimeException("Ejemplar no encontrado con id: " + id);
        }
        ejemplarRepository.deleteById(id);
    }

    public EjemplarResponse addEjemplarToLibro(Long libroId, EjemplarRequest request) {
        Libro libro = libroRepository.findById(libroId)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado con id: " + libroId));

        Ejemplar ejemplar = Ejemplar.builder()
                .codigoEjemplar(request.codigoEjemplar())
                .estado(request.estado())
                .libro(libro)
                .build();

        Ejemplar savedEjemplar = ejemplarRepository.save(ejemplar);
        return convertToResponse(savedEjemplar);
    }

    public void removeEjemplarFromLibro(Long libroId, Long ejemplarId) {
        Ejemplar ejemplar = ejemplarRepository.findById(ejemplarId)
                .orElseThrow(() -> new RuntimeException("Ejemplar no encontrado con id: " + ejemplarId));

        if (!ejemplar.getLibro().getId().equals(libroId)) {
            throw new RuntimeException("El ejemplar no pertenece al libro especificado");
        }

        ejemplarRepository.deleteById(ejemplarId);
    }

    private EjemplarResponse convertToResponse(Ejemplar ejemplar) {
        return new EjemplarResponse(
                ejemplar.getId(),
                ejemplar.getCodigoEjemplar(),
                ejemplar.getEstado(),
                ejemplar.getLibro().getId(),
                ejemplar.getLibro().getTitulo()
        );
    }
}
