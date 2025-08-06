# 🗣️ Foro Hub - API REST con Java Spring Boot

![Java](https://img.shields.io/badge/Java-17-orange?logo=java&style=for-the-badge)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5.3-brightgreen?logo=spring&style=for-the-badge)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?logo=mysql&style=for-the-badge)
![JWT](https://img.shields.io/badge/JWT-Security-yellowgreen?style=for-the-badge)
![Swagger](https://img.shields.io/badge/Swagger-API-blue?logo=swagger&style=for-the-badge)

---

## 🔍 Descripción general

Este proyecto es una **API REST de un foro online**, construida con Java Spring Boot para manejar usuarios y posts (topics).  
Incluye funcionalidades completas de CRUD, seguridad basada en JWT con Spring Security, validaciones con DTOs y records, y documentación Swagger UI.

El proyecto está organizado en paquetes limpios para una arquitectura mantenible y escalable.

---
Incluye seguridad con Spring Security y autenticación mediante tokens JWT para proteger los endpoints.  
La API está documentada con SpringDoc OpenAPI para facilitar su consumo y pruebas.

---


## 📁 Estructura del proyecto

src/main/java/com/Alura/forohub
│
├── controller
│ ├── AutenticacionController.java (login y generación JWT)
│ ├── UsuarioController.java (CRUD usuarios)
│ └── TopicController.java (CRUD topics)
│
├── dto
│ ├── usuario
│ │ ├── UsuarioDTO.java (registro usuario)
│ │ ├── DetalleUsuario.java (respuesta usuario)
│ │ ├── UpdateUsuarioDTO.java (actualización)
│ │ └── DatosAutenticacion.java (login)
│ │
│ └── topic
│ ├── TopicDTO.java (creación/actualización topic)
│ └── DetalleTopic.java (respuesta topic)
│
├── infraestructura
│ ├── security
│ │ ├── SecurityConfiguration.java
│ │ ├── SecurityFilter.java (validación JWT)
│ │ ├── TokenService.java (generación/verificación JWT)
│ │ └── DatosTokenJWT.java (DTO para token)
│ │
│ ├── exception
│ │ ├── GestorDeErrores.java (manejo global de errores)
│ │ └── myException (excepciones personalizadas)
│ │
│ └── SpringDocConfiguration.java (configuración Swagger/OpenAPI)
│
├── mapper
│ ├── UsuarioMapper.java
│ └── TopicMapper.java
│
├── model
│ ├── Usuario.java
│ └── Topic.java
│
├── repository
│ ├── IUsuarioRepository.java
│ └── ITopicRepository.java
│
└── service
├── interfaces
│ ├── IUsuarioService.java
│ └── ITopicService.java
└── impl
├── UsuarioService.java
├── TopicService.java
└── AutenticacionService.java


---

## 🚀 Funcionalidades principales

### Usuarios  
- CRUD completo: crear, listar, buscar por ID, actualizar, eliminar.  
- Validación de datos con DTOs usando records.  
- Control de errores personalizados: usuario no encontrado, email duplicado, etc.  
- Seguridad para acceso con roles y JWT.  

### Topics (Posts)  
- CRUD completo con estados automáticos para el post (`Status_post` enum).  
- Asociación con usuarios (autor).  
- Validaciones y manejo de errores personalizados.  
- Listados y búsquedas eficientes con JPQL.  

---

## 🔐 Seguridad y autenticación

- **JWT**: token JWT generado en el login para autenticar peticiones.  
- Endpoints `/login` y `/usuario/crear` públicos, resto protegidos.  
- Filtro de seguridad que valida token en cada request y carga usuario en contexto.  
- Tokens con expiración a 2 horas (horario Argentina -03:00).  
- Passwords almacenadas con BCrypt.

---

## 📦 Tecnologías y dependencias

- Java 17  
- Spring Boot 3.5.3  
- Spring Security + JWT (Auth0)  
- Spring Data JPA + Hibernate  
- MySQL 8  
- Lombok  
- SpringDoc OpenAPI (Swagger UI)  
- Maven  

---

🔎 Documentación Swagger UI
Puedes acceder a la documentación de la API y probar los endpoints en:

http://localhost:8080/swagger-ui.html

Usar token para acceder a endpoints protegidos:

📚 Ejemplos de DTOs con Records

public record UsuarioDTO(
  @NotBlank @Size(min = 3, max = 20) String login,
  @NotBlank @Email String email,
  @NotBlank @Size(min = 6) String password
) 

👨‍💻 Autor
Jhonny Jefferson Rodriguez Perez

GitHub: JeffRodriguez23

LinkedIn: linkedin.com/in/jhonny-jefferson-rodriguez-perez-4a022a34b

Email: rodri.jeff24@gmail.com

Gracias por visitar mi repositorio!
Foro Hub - Proyecto final curso Spring Boot Alura Latam

