package com.example.SegundoProyectoSpringMySQL.controllers;

import com.example.SegundoProyectoSpringMySQL.DTO.PrestamoRequest;
import com.example.SegundoProyectoSpringMySQL.entities.Prestamo;
import com.example.SegundoProyectoSpringMySQL.services.PrestamoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/prestamos")
@RequiredArgsConstructor
public class PrestamoController {
    private final PrestamoService prestamoService;

    @GetMapping
    public ResponseEntity<List<Prestamo>> obtenerTodosPrestamos() {
        return ResponseEntity.ok(prestamoService.obtenerTodosPrestamos());
    }

    @GetMapping("?devueltos==false")
    public ResponseEntity<?> get() {
        return ResponseEntity.ok(prestamoService.obtenerNoDevueltos());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<?> crearPrestamo(@RequestBody PrestamoRequest prestamoRequest) {
        return ResponseEntity.ok(prestamoService.crearPrestamo(prestamoRequest));
    }

}
