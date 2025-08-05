package com.Alura.forohub.dto.topic;

import java.time.LocalDate;

public record DetalleTopic(Long id,
                           String titulo,
                           String mensaje,
                           String curso,
                           String autorUsername,
                           LocalDate fechaCreacion,
                           String status) {
}
