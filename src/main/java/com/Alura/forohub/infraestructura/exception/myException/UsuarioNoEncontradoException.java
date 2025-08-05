package com.Alura.forohub.infraestructura.exception.myException;

public class UsuarioNoEncontradoException extends RuntimeException {

    public UsuarioNoEncontradoException(Long id) {
        super("Usuario con id " + id + " no encontrado.");
    }

    public UsuarioNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
