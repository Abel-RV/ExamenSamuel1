package com.example.SegundoProyectoSpringMySQL.repositories;

import com.example.SegundoProyectoSpringMySQL.entities.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {
}
