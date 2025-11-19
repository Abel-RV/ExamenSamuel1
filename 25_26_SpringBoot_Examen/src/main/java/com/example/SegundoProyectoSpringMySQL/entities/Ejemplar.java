package com.example.SegundoProyectoSpringMySQL.entities;

import jakarta.persistence.*;
import lombok.*;

@Setter @Getter @Builder @AllArgsConstructor
@NoArgsConstructor
@Entity
public class Ejemplar {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String codigoEjemplar;

    @Enumerated(EnumType.STRING)
    private EstadoEjemplar estado;

    @ManyToOne
    @JoinColumn(name = "libro_id")
    private Libro libro;

    @OneToOne(mappedBy = "ejemplar", cascade = CascadeType.ALL, orphanRemoval = true)
    private Prestamo prestamo;

    public enum EstadoEjemplar {
        DISPONIBLE,
        PRESTADO,
        PERDIDO
    }
}
