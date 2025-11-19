package com.example.SegundoProyectoSpringMySQL.config;

import com.example.SegundoProyectoSpringMySQL.entities.Ejemplar;
import com.example.SegundoProyectoSpringMySQL.entities.Libro;
import com.example.SegundoProyectoSpringMySQL.entities.Usuario;
import com.example.SegundoProyectoSpringMySQL.repositories.EjemplarRepository;
import com.example.SegundoProyectoSpringMySQL.repositories.LibroRepository;
import com.example.SegundoProyectoSpringMySQL.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.util.ArrayList;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final PasswordEncoder passwordEncoder;

    @Bean
    public CommandLineRunner initData(
            UsuarioRepository usuarioRepository,
            LibroRepository libroRepository,
            EjemplarRepository ejemplarRepository) {

        return args -> {
            // Solo inicializar si la BD está vacía
            if (usuarioRepository.count() > 0) {
                return;
            }

            System.out.println("Inicializando datos de ejemplo...");

            // ===== USUARIOS =====
            Usuario admin = Usuario.builder()
                    .email("admin@test.com")
                    .password(passwordEncoder.encode("1234"))
                    .nombre("Admin")
                    .apellidos("Sistema")
                    .roles("ROLE_ADMIN")
                    .build();

            Usuario bibliotecario = Usuario.builder()
                    .email("biblio@test.com")
                    .password(passwordEncoder.encode("1234"))
                    .nombre("María")
                    .apellidos("García López")
                    .roles("ROLE_BIBLIOTECARIO")
                    .build();

            Usuario user1 = Usuario.builder()
                    .email("pepe@test.com")
                    .password(passwordEncoder.encode("1234"))
                    .nombre("Pepe")
                    .apellidos("Pérez Martínez")
                    .roles("ROLE_USER")
                    .build();

            Usuario user2 = Usuario.builder()
                    .email("ana@test.com")
                    .password(passwordEncoder.encode("1234"))
                    .nombre("Ana")
                    .apellidos("Rodríguez Sánchez")
                    .roles("ROLE_USER")
                    .build();

            usuarioRepository.save(admin);
            usuarioRepository.save(bibliotecario);
            usuarioRepository.save(user1);
            usuarioRepository.save(user2);

            // ===== LIBROS =====
            Libro libro1 = Libro.builder()
                    .autor("Gabriel García Márquez")
                    .titulo("Cien años de soledad")
                    .fechaPublicacion(LocalDate.of(1967, 6, 5))
                    .ejemplares(new ArrayList<>())
                    .build();

            Libro libro2 = Libro.builder()
                    .autor("Isabel Allende")
                    .titulo("La casa de los espíritus")
                    .fechaPublicacion(LocalDate.of(1982, 1, 1))
                    .ejemplares(new ArrayList<>())
                    .build();

            Libro libro3 = Libro.builder()
                    .autor("Miguel de Cervantes")
                    .titulo("Don Quijote de la Mancha")
                    .fechaPublicacion(LocalDate.of(1605, 1, 16))
                    .ejemplares(new ArrayList<>())
                    .build();

            Libro libro4 = Libro.builder()
                    .autor("J.K. Rowling")
                    .titulo("Harry Potter y la piedra filosofal")
                    .fechaPublicacion(LocalDate.of(1997, 6, 26))
                    .ejemplares(new ArrayList<>())
                    .build();

            libroRepository.save(libro1);
            libroRepository.save(libro2);
            libroRepository.save(libro3);
            libroRepository.save(libro4);

            // ===== EJEMPLARES =====
            Ejemplar ej1 = Ejemplar.builder()
                    .codigoEjemplar("EJ-0001")
                    .estado(Ejemplar.EstadoEjemplar.DISPONIBLE)
                    .libro(libro1)
                    .build();

            Ejemplar ej2 = Ejemplar.builder()
                    .codigoEjemplar("EJ-0002")
                    .estado(Ejemplar.EstadoEjemplar.DISPONIBLE)
                    .libro(libro1)
                    .build();

            Ejemplar ej3 = Ejemplar.builder()
                    .codigoEjemplar("EJ-0003")
                    .estado(Ejemplar.EstadoEjemplar.DISPONIBLE)
                    .libro(libro2)
                    .build();

            Ejemplar ej4 = Ejemplar.builder()
                    .codigoEjemplar("EJ-0004")
                    .estado(Ejemplar.EstadoEjemplar.DISPONIBLE)
                    .libro(libro3)
                    .build();

            Ejemplar ej5 = Ejemplar.builder()
                    .codigoEjemplar("EJ-0005")
                    .estado(Ejemplar.EstadoEjemplar.PRESTADO)
                    .libro(libro3)
                    .build();

            Ejemplar ej6 = Ejemplar.builder()
                    .codigoEjemplar("EJ-0006")
                    .estado(Ejemplar.EstadoEjemplar.DISPONIBLE)
                    .libro(libro4)
                    .build();

            Ejemplar ej7 = Ejemplar.builder()
                    .codigoEjemplar("EJ-0007")
                    .estado(Ejemplar.EstadoEjemplar.PERDIDO)
                    .libro(libro4)
                    .build();

            ejemplarRepository.save(ej1);
            ejemplarRepository.save(ej2);
            ejemplarRepository.save(ej3);
            ejemplarRepository.save(ej4);
            ejemplarRepository.save(ej5);
            ejemplarRepository.save(ej6);
            ejemplarRepository.save(ej7);

            System.out.println("===== DATOS DE EJEMPLO CREADOS =====");
            System.out.println("\n--- USUARIOS DISPONIBLES ---");
            System.out.println("Admin:         admin@test.com / 1234");
            System.out.println("Bibliotecario: biblio@test.com / 1234");
            System.out.println("Usuario 1:     pepe@test.com / 1234");
            System.out.println("Usuario 2:     ana@test.com / 1234");
            System.out.println("\n--- LIBROS CREADOS: " + libroRepository.count() + " ---");
            System.out.println("--- EJEMPLARES CREADOS: " + ejemplarRepository.count() + " ---");
            System.out.println("=====================================\n");
        };
    }
}
