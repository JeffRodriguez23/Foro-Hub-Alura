package com.Alura.forohub.dto.usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public record UpdateUsuarioDTO(@Size(min = 3, max = 20, message = "Debe tener entre 3 y 20 caracteres")
                               String login,
                               @Email(message = "Debe ser un email válido")
                               String email,
                               @Size(min = 6, message = "Debe tener al menos 6 caracteres")
                               String password) {
}
