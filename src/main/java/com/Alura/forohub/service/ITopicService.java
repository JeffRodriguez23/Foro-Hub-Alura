package com.Alura.forohub.service;



import com.Alura.forohub.dto.topic.DetalleTopic;
import com.Alura.forohub.dto.topic.TopicDTO;
import com.Alura.forohub.model.Topic;

import java.util.List;

public interface ITopicService {

    Topic crearTopic(TopicDTO topicDTO);
    DetalleTopic buscarTopicPorId(Long id);
    DetalleTopic actualizarTopic(Long id , TopicDTO topicDTO);
    List<DetalleTopic> listarTopic();
    void eliminarTopic (Long id);
}
