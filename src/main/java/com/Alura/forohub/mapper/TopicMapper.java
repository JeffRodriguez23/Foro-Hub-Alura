package com.Alura.forohub.mapper;

import com.Alura.forohub.dto.topic.DetalleTopic;
import com.Alura.forohub.dto.topic.TopicDTO;
import com.Alura.forohub.dto.usuario.DetalleUsuario;
import com.Alura.forohub.enums.Status_post;
import com.Alura.forohub.model.Topic;
import com.Alura.forohub.model.Usuario;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class TopicMapper {
    // De Entity a DTO de detalle
    public DetalleTopic topicToDetalle(Topic topic) {
        return new DetalleTopic(
                topic.getId(),
                topic.getTitulo(),
                topic.getMensaje(),
                topic.getCurso(),
                topic.getAutor().getLogin(), // O .getUsername(), según tu entidad
                topic.getFechaCreacion(),
                topic.getStatus().name()
        );
    }

    // De DTO de creación a Entity (requiere autor externo como parámetro)
    public Topic registroDTOToTopic(TopicDTO dto, Usuario autor) {
        return Topic.builder()
                .titulo(dto.titulo())
                .mensaje(dto.mensaje())
                .curso(dto.curso())
                .fechaCreacion(LocalDate.now())
                .status(Status_post.NO_RESPONDIDO) // Siempre inicia así
                .autor(autor)
                .build();
    }

    public List<DetalleTopic> topicToTopicListDTO(List<Topic>topics){
        return topics.stream()
                .map(this::topicToDetalle)
                .toList();
    }
}
