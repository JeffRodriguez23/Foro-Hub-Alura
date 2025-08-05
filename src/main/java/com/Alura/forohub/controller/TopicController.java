package com.Alura.forohub.controller;


import com.Alura.forohub.dto.topic.DetalleTopic;
import com.Alura.forohub.dto.topic.TopicDTO;
import com.Alura.forohub.mapper.TopicMapper;
import com.Alura.forohub.model.Topic;
import com.Alura.forohub.service.impl.TopicService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/topic")
@SecurityRequirement(name = "bearer-key")
public class TopicController {

    @Autowired
    private TopicService topicService;

    @Autowired
    private TopicMapper  topicMapper;


    @PostMapping("/create")
    public ResponseEntity<?>crearTopic(@RequestBody @Valid TopicDTO topicDTO, UriComponentsBuilder uriBuilder){
        Topic topic=topicService.crearTopic(topicDTO);

        URI uri=uriBuilder.path("/topic/{id}").buildAndExpand(topic.getId()).toUri();
        DetalleTopic detalleTopic=topicMapper.topicToDetalle(topic);

        return ResponseEntity.created(uri).body(detalleTopic);

    }

    @PostMapping("/update/{id}")
    public ResponseEntity<DetalleTopic>actualizarTopic(@RequestBody @Valid TopicDTO topicDTO, @PathVariable Long id){
        DetalleTopic detalleTopic=topicService.actualizarTopic(id,topicDTO);
        return ResponseEntity.ok(detalleTopic);
    }

    @GetMapping("/findbyid/{id}")
    public ResponseEntity<DetalleTopic>buscarTopicPorId(@PathVariable Long id){
        DetalleTopic detalleTopic=topicService.buscarTopicPorId(id);
        return ResponseEntity.ok(detalleTopic);
    }

    @GetMapping("/findall")
    public ResponseEntity<List<DetalleTopic>>listarTopics(){
        List<DetalleTopic>detalleTopicList=topicService.listarTopic();
        return ResponseEntity.ok(detalleTopicList);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void>eliminarTopic(@PathVariable Long id){
        topicService.eliminarTopic(id);
        return ResponseEntity.noContent().build();
    }






}
