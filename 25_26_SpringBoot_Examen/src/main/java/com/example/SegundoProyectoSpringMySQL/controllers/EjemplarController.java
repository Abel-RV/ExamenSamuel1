package com.example.SegundoProyectoSpringMySQL.controllers;

import com.example.SegundoProyectoSpringMySQL.DTO.EjemplarRequest;
import com.example.SegundoProyectoSpringMySQL.DTO.EjemplarResponse;
import com.example.SegundoProyectoSpringMySQL.services.EjemplarService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ejemplares")
@RequiredArgsConstructor
public class EjemplarController {

    private final EjemplarService ejemplarService;

    @GetMapping
    public ResponseEntity<List<EjemplarResponse>> getAllEjemplares() {
        return ResponseEntity.ok(ejemplarService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EjemplarResponse> getEjemplarById(@PathVariable Long id) {
        return ResponseEntity.ok(ejemplarService.findById(id));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<EjemplarResponse> createEjemplar(@RequestBody EjemplarRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ejemplarService.create(request));
    }
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<EjemplarResponse> updateEjemplar(@PathVariable Long id, @RequestBody EjemplarRequest request) {
        return ResponseEntity.ok(ejemplarService.update(id, request));
    }
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEjemplar(@PathVariable Long id) {
        ejemplarService.delete(id);
        return ResponseEntity.noContent().build();
    }
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/libros/{libroId}/ejemplares")
    public ResponseEntity<EjemplarResponse> addEjemplarToLibro(
            @PathVariable Long libroId,
            @RequestBody EjemplarRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ejemplarService.addEjemplarToLibro(libroId, request));
    }
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/libros/{libroId}/ejemplares/{ejemplarId}")
    public ResponseEntity<Void> removeEjemplarFromLibro(
            @PathVariable Long libroId,
            @PathVariable Long ejemplarId) {
        ejemplarService.removeEjemplarFromLibro(libroId, ejemplarId);
        return ResponseEntity.noContent().build();
    }
}
