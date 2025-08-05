package com.Alura.forohub.dto.usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UsuarioDTO(
        @NotBlank(message = "El nombre de usuario es obligatorio")
        @Size(min = 3, max = 20, message = "Debe tener entre 3 y 20 caracteres")
        String login,
        @NotBlank(message = "El email es obligatorio")
        @Email(message = "Debe ser un email válido")
        String email,
        @NotBlank(message = "La contraseña es obligatoria")
        @Size(min = 6, message = "Debe tener al menos 6 caracteres")
        String password) {
}
