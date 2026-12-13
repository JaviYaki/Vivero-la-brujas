package org.example.examen.dao;

public class PersistenciaException extends Exception {

    public PersistenciaException(String message, Throwable causa) {
        super(message, causa);
    }
}
