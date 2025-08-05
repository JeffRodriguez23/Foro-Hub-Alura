package com.Alura.forohub.service.impl;

import com.Alura.forohub.dto.topic.DetalleTopic;
import com.Alura.forohub.dto.topic.TopicDTO;
import com.Alura.forohub.infraestructura.exception.myException.TituloDuplicadoException;
import com.Alura.forohub.infraestructura.exception.myException.TopicNoEncontradoException;
import com.Alura.forohub.infraestructura.exception.myException.UsuarioNoEncontradoException;
import com.Alura.forohub.mapper.TopicMapper;
import com.Alura.forohub.model.Topic;
import com.Alura.forohub.model.Usuario;
import com.Alura.forohub.repository.ITopicRepository;
import com.Alura.forohub.repository.IUsuarioRepository;
import com.Alura.forohub.service.ITopicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class TopicService implements ITopicService {

    @Autowired
    private ITopicRepository topicRepository;

    @Autowired
    private TopicMapper topicMapper;

    @Autowired
    private IUsuarioRepository usuarioRepository;

    @Override
    public Topic crearTopic(TopicDTO topicDTO) {

        // Validamos que el mail no exista
        if (topicRepository.existsByTitulo(topicDTO.titulo())) {
            throw new TituloDuplicadoException(topicDTO.titulo());
        }

        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        Usuario usuario = usuarioRepository.findUsuarioByLogin(username)
                .orElseThrow(() -> new UsuarioNoEncontradoException("Usuario logueado no encontrado: " + username));

        Topic topic = topicMapper.registroDTOToTopic(topicDTO, usuario);
        topicRepository.save(topic);

        return topic;

    }

    @Override
    public DetalleTopic buscarTopicPorId(Long id) {
        return topicRepository.findById(id)
                .map(topicMapper::topicToDetalle)
                .orElseThrow(() -> new UsuarioNoEncontradoException(id));
    }

    @Override
    public DetalleTopic actualizarTopic(Long id, TopicDTO topicDTO) {
        Topic topic = topicRepository.findById(id).
                orElseThrow(() -> new TopicNoEncontradoException(id));
        if (topicDTO.titulo() != null && !topicDTO.titulo().isBlank())
            topic.setTitulo(topicDTO.titulo());
        if (topicDTO.mensaje() != null)
            topic.setMensaje(topicDTO.mensaje());
        if (topicDTO.curso() != null)
            topic.setCurso(topicDTO.curso());

        topicRepository.save(topic);
        return topicMapper.topicToDetalle(topic);
    }

    @Override
    public List<DetalleTopic> listarTopic() {
        List<Topic> topicos = topicRepository.findAll();
        return topicMapper.topicToTopicListDTO(topicos);
    }

    @Override
    public void eliminarTopic(Long id) {
        Topic topic = topicRepository.findById(id)
                .orElseThrow(() -> new TopicNoEncontradoException(id));
        topicRepository.delete(topic);

    }
}
