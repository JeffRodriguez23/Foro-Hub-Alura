package com.Alura.forohub.infraestructura.exception.myException;

public class TopicNoEncontradoException extends RuntimeException{

    public TopicNoEncontradoException(Long id) {
        super("Topic con id " + id + " no encontrado.");
    }

}
