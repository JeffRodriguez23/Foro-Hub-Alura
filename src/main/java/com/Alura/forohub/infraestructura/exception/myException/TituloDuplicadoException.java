package com.Alura.forohub.infraestructura.exception.myException;

public class TituloDuplicadoException extends  RuntimeException{

    public TituloDuplicadoException(String titulo) {
        super("El titulo '" + titulo + "' ya existe.");
    }
}
