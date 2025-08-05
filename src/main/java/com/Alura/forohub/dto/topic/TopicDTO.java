package com.Alura.forohub.dto.topic;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


public record TopicDTO(@NotBlank(message = "El titulo del Topico es Obligatorio")
                       @Size(min = 5, max = 50, message = "Debe tener entre 5 y 50 caracteres")
                       String titulo,
                       @NotBlank(message = "El Mensaje no puede estar vacio")
                       String mensaje,
                       @NotBlank(message = "Este Campo no puede estar vacio")
                       @Size(min = 5, max = 20, message = "Debe tener entre 5 y 20 caracteres")
                       String curso) {

}
