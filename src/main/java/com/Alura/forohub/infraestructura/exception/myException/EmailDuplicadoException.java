package com.Alura.forohub.infraestructura.exception.myException;

public class EmailDuplicadoException extends  RuntimeException {

        public EmailDuplicadoException(String email) {

            super("El email '" + email + "' ya está registrado.");
        }

}
