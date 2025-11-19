# Sistema de Gestión de Biblioteca - Proyecto Base para Examen

Sistema de gestión de biblioteca desarrollado con Spring Boot, MySQL y autenticación JWT. Este proyecto está configurado como **base para un examen de 3 horas** donde los alumnos deben implementar funcionalidades específicas.

---

## 📋 Índice

- [Estado Actual del Proyecto](#-estado-actual-del-proyecto)
- [Tecnologías](#-tecnologías)
- [Entidades del Sistema](#-entidades-del-sistema)
- [Endpoints Disponibles](#-endpoints-disponibles)
- [Seguridad y Roles](#-seguridad-y-roles)
- [Configuración y Ejecución](#-configuración-y-ejecución)
- [Datos de Prueba](#-datos-de-prueba)
- [Ejercicios del Examen](#-ejercicios-del-examen)

---

## 🎯 Estado Actual del Proyecto

### ✅ Implementado y Funcional:

- **Autenticación JWT** completa (login y registro)
- **CRUD de Libros** completo (sin validaciones)
- **CRUD de Ejemplares** completo
- **Sistema de Usuarios** con roles
- **Endpoint GET /usuarios** (sin restricción de seguridad)
- **DataInitializer** que carga datos de ejemplo automáticamente
- **Repositorios** de Usuario, Libro y Ejemplar

### ❌ Por Implementar (Ejercicios del Examen):

- **GlobalExceptionHandler** para manejo de errores
- **Validaciones** en DTOs (LoginRequest, RegisterRequest, LibroRequest)
- **Lógica de registro** (password2, email duplicado)
- **Endpoint de perfil** (GET /usuarios/perfil)
- **Entidad Prestamo** con sus relaciones
- **PrestamoRepository** con métodos custom
- **PrestamoController** con gestión de préstamos
- **Configuración de seguridad** por roles 

---

## 🛠️ Tecnologías

- **Java 21**
- **Spring Boot 3.5.6**
   - Spring Data JPA
   - Spring Security
   - Spring Web
   - OAuth2 Resource Server (JWT)
- **MySQL** (Base de datos: `mensajes`)
- **Lombok**
- **BCrypt** (encriptación de contraseñas)
- **JJWT 0.12.6** (generación de tokens)
- **Maven**

---

## 📊 Entidades del Sistema

### 1. **Usuario** ✅ Implementada

```java
@Entity
public class Usuario implements UserDetails {
    private Long id;
    private String nombre;
    private String apellidos;
    private String email;        // Único
    private String password;     // Encriptado con BCrypt
    private String roles;        // "ROLE_USER,ROLE_ADMIN,ROLE_BIBLIOTECARIO"
}
```

**Características:**
- Implementa `UserDetails` para integración con Spring Security
- Email único en la base de datos
- Contraseñas encriptadas con BCrypt
- Sistema de roles separados por comas

---

### 2. **Libro** ✅ Implementada

```java
@Entity
public class Libro {
    private Long id;
    private String autor;
    private String titulo;
    private LocalDate fechaPublicacion;

    @OneToMany(mappedBy = "libro", cascade = CascadeType.ALL)
    private List<Ejemplar> ejemplares;
}
```

**Relaciones:**
- Un libro puede tener muchos ejemplares

---

### 3. **Ejemplar** ✅ Implementada

```java
@Entity
public class Ejemplar {
    private Long id;
    private String codigoEjemplar;     // Ej: "EJ-0001"
    private EstadoEjemplar estado;     // DISPONIBLE, PRESTADO, PERDIDO

    @ManyToOne
    private Libro libro;
}

public enum EstadoEjemplar {
    DISPONIBLE,
    PRESTADO,
    PERDIDO
}
```

**Relaciones:**
- Muchos ejemplares pertenecen a un libro

---

### 4. **Prestamo** ❌ No Implementada 


---

## 🌐 Endpoints Disponibles

### 🔓 Públicos (sin autenticación)

#### **POST /auth/login**
Login de usuario.

**Request:**
```json
{
  "email": "admin@test.com",
  "password": "1234"
}
```

**Response:** `200 OK`
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

**Errores:**
- `401 Unauthorized` - Credenciales incorrectas
- `500 Internal Server Error` - Error del servidor

---

#### **POST /auth/register**
Registro de nuevo usuario.

**Request:**
```json
{
  "email": "nuevo@test.com",
  "password": "1234",
  "nombre": "Juan",
  "apellidos": "Pérez García"
}
```

**Response:** `201 Created`
```json
{
  "mensaje": "Usuario registrado correctamente"
}
```

**Nota:** Por defecto asigna el rol `ROLE_USER`

---

### 🔒 Protegidos (requieren autenticación)

**Incluir en todas las peticiones:**
```
Authorization: Bearer {token}
```

---

### 📚 Libros

#### **GET /libros**
Listar todos los libros.

**Response:** `200 OK`
```json
[
  {
    "id": 1,
    "autor": "Gabriel García Márquez",
    "titulo": "Cien años de soledad",
    "fechaPublicacion": "1967-06-05"
  }
]
```

#### **GET /libros/{id}**
Obtener libro por ID.

**Response:** `200 OK`
```json
{
  "id": 1,
  "autor": "Gabriel García Márquez",
  "titulo": "Cien años de soledad",
  "fechaPublicacion": "1967-06-05"
}
```

#### **POST /libros**
Crear un nuevo libro.

**Request:**
```json
{
  "autor": "Federico García Lorca",
  "titulo": "Bodas de sangre",
  "fechaPublicacion": "1933-03-08"
}
```

**Response:** `201 Created`

#### **PUT /libros/{id}**
Actualizar un libro existente.

**Request:**
```json
{
  "autor": "Federico García Lorca",
  "titulo": "Bodas de sangre (Edición revisada)",
  "fechaPublicacion": "1933-03-08"
}
```

**Response:** `200 OK`

#### **DELETE /libros/{id}**
Eliminar un libro.

**Response:** `204 No Content`

---

### 📖 Ejemplares

#### **GET /ejemplares**
Listar todos los ejemplares.

**Response:** `200 OK`
```json
[
  {
    "id": 1,
    "codigoEjemplar": "EJ-0001",
    "estado": "DISPONIBLE",
    "libroId": 1,
    "libroTitulo": "Cien años de soledad"
  }
]
```

#### **GET /ejemplares/{id}**
Obtener ejemplar por ID.

#### **POST /ejemplares**
Crear un nuevo ejemplar.

**Request:**
```json
{
  "codigoEjemplar": "EJ-0010",
  "estado": "DISPONIBLE",
  "libroId": 1
}
```

**Response:** `201 Created`

#### **PUT /ejemplares/{id}**
Actualizar un ejemplar.

#### **DELETE /ejemplares/{id}**
Eliminar un ejemplar.

**Response:** `204 No Content`

---

### 👤 Usuarios

#### **GET /usuarios/perfil** ❌ No Implementado 

Obtener datos del usuario autenticado.


---

#### **GET /usuarios** ⚠️ Implementado SIN seguridad

Listar todos los usuarios del sistema.

**Response:** `200 OK`
```json
[
  {
    "id": 1,
    "nombre": "Admin",
    "apellidos": "Sistema",
    "email": "admin@test.com",
    "roles": "ROLE_ADMIN"
  },
  {
    "id": 2,
    "nombre": "María",
    "apellidos": "García López",
    "email": "biblio@test.com",
    "roles": "ROLE_BIBLIOTECARIO"
  }
]
```

---

### 📋 Préstamos ❌ No Implementados 

#### **POST /prestamos**
Crear un nuevo préstamo.


**Validaciones requeridas:**
- Usuario debe existir
- Ejemplar debe existir
- Ejemplar debe estar DISPONIBLE
- Al crear: cambiar estado a PRESTADO
- fechaPrestamo = hoy
- fechaPrevistaDevolucion = hoy + 7 días

---

#### **GET /prestamos**
Listar todos los préstamos.

---

#### **GET /prestamos?devueltos=false**
Filtrar préstamos por estado de devolución.

**Parámetros:**
- `devueltos=true` → Solo préstamos devueltos 
- `devueltos=false` → Solo préstamos NO devueltos 
- Sin parámetro → Todos los préstamos

---

## 🔐 Seguridad y Roles

### Roles del Sistema

| Rol | Descripción |
|-----|-------------|
| `ROLE_USER` | Usuario normal (asignado por defecto al registrarse) |
| `ROLE_BIBLIOTECARIO` | Bibliotecario (gestiona préstamos) |
| `ROLE_ADMIN` | Administrador (acceso total) |

---

### Configuración Actual (Básica)


**⚠️ Por implementar en Ejercicio 7:**
- POST, PUT, DELETE → Solo `ROLE_ADMIN`
- GET /usuarios → Solo `ROLE_ADMIN` y `ROLE_BIBLIOTECARIO`

---

### Autenticación JWT

1. **Login:** El usuario envía email y password
2. **Token:** El servidor genera un JWT válido por 24 horas
3. **Uso:** Incluir token en header `Authorization: Bearer {token}`
4. **Validación:** Spring Security valida automáticamente el token

**Estructura del Token:**
```json
{
  "sub": "admin@test.com",
  "roles": "ROLE_ADMIN",
  "iat": 1234567890,
  "exp": 1234654290
}
```

---

## ⚙️ Configuración y Ejecución

### 1. Requisitos Previos

- **Java 21** instalado
- **Maven 3.8+** instalado
- **MySQL 8.0+** en ejecución
- **Puerto 8080** disponible

---

### 2. Configurar Base de Datos

Crear la base de datos en MySQL:

```sql
CREATE DATABASE mensajes;
```

**Archivo:** `src/main/resources/application.properties`

```properties
# MySQL
spring.datasource.url=jdbc:mysql://localhost:3306/mensajes
spring.datasource.username=alumno
spring.datasource.password=alumno
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

---

### 3. Ejecutar el Proyecto

```bash
# Compilar
mvn clean install

# Ejecutar
mvn spring-boot:run
```

**O desde tu IDE:**
- Ejecutar la clase `SegundoProyectoSpringMySqlApplication.java`

---

### 4. Verificar Funcionamiento

Al iniciar, verás en consola:

```
===== DATOS DE EJEMPLO CREADOS =====

--- USUARIOS DISPONIBLES ---
Admin:         admin@test.com / 1234
Bibliotecario: biblio@test.com / 1234
Usuario 1:     pepe@test.com / 1234
Usuario 2:     ana@test.com / 1234

--- LIBROS CREADOS: 4 ---
--- EJEMPLARES CREADOS: 7 ---
=====================================
```

---

## 🗂️ Datos de Prueba

### Usuarios Precargados

| Email | Password | Rol | Nombre Completo |
|-------|----------|-----|-----------------|
| admin@test.com | 1234 | ROLE_ADMIN | Admin Sistema |
| biblio@test.com | 1234 | ROLE_BIBLIOTECARIO | María García López |
| pepe@test.com | 1234 | ROLE_USER | Pepe Pérez Martínez |
| ana@test.com | 1234 | ROLE_USER | Ana Rodríguez Sánchez |

---

### Libros Precargados

| ID | Título | Autor | Fecha |
|----|--------|-------|-------|
| 1 | Cien años de soledad | Gabriel García Márquez | 1967-06-05 |
| 2 | La casa de los espíritus | Isabel Allende | 1982-01-01 |
| 3 | Don Quijote de la Mancha | Miguel de Cervantes | 1605-01-16 |
| 4 | Harry Potter y la piedra filosofal | J.K. Rowling | 1997-06-26 |

---

### Ejemplares Precargados

| Código | Libro | Estado |
|--------|-------|--------|
| EJ-0001 | Cien años de soledad | DISPONIBLE |
| EJ-0002 | Cien años de soledad | DISPONIBLE |
| EJ-0003 | La casa de los espíritus | DISPONIBLE |
| EJ-0004 | Don Quijote de la Mancha | DISPONIBLE |
| EJ-0005 | Don Quijote de la Mancha | PRESTADO |
| EJ-0006 | Harry Potter | DISPONIBLE |
| EJ-0007 | Harry Potter | PERDIDO |

**Nota:** EJ-0005 está PRESTADO para probar validaciones (no se puede prestar dos veces)

---

---

## 📂 Estructura del Proyecto

```
src/main/java/com/example/SegundoProyectoSpringMySQL/
├── config/
│   ├── DataInitializer.java        ✅ Carga datos de ejemplo
│   └── SecurityConfig.java         ✅ Configuración JWT (básica)
├── controllers/
│   ├── AuthController.java         ✅ Login y registro (sin validaciones)
│   ├── EjemplarController.java     ✅ CRUD completo
│   ├── LibroController.java        ✅ CRUD completo (sin @Valid)
├── DTO/
│   ├── EjemplarRequest.java        ✅
│   ├── EjemplarResponse.java       ✅
│   ├── LibroResponse.java          ✅
│   └── UsuarioResponse.java        ✅
├── entities/
│   ├── Ejemplar.java               ✅ Con enum EstadoEjemplar
│   ├── Libro.java                  ✅
│   └── Usuario.java                ✅ Implementa UserDetails
├── errors/
├── repositories/
│   ├── EjemplarRepository.java     ✅
│   ├── LibroRepository.java        ✅
│   └── UsuarioRepository.java      ✅
├── services/
│   ├── CustomUserDetailsService.java ✅ Para autenticación
│   ├── EjemplarService.java        ✅
│   ├── JwtService.java             ✅ Genera tokens
│   └── LibroService.java           ✅
└── SegundoProyectoSpringMySqlApplication.java ✅
```

---

## 🧪 Ejemplos de Peticiones (Postman/cURL)

### Login

```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "admin@test.com",
    "password": "1234"
  }'
```

### Listar Libros (con token)

```bash
curl -X GET http://localhost:8080/libros \
  -H "Authorization: Bearer {tu_token_aqui}"
```

### Crear Libro

```bash
curl -X POST http://localhost:8080/libros \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer {tu_token_aqui}" \
  -d '{
    "autor": "Pablo Neruda",
    "titulo": "Veinte poemas de amor",
    "fechaPublicacion": "1924-06-16"
  }'
```

---
