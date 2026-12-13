package org.example.examen.dao;

import org.example.examen.model.Especimen;

import java.util.List;

public interface EspecimenDAO {

    List<Especimen> obtenerTodos() throws PersistenciaException;

    Especimen buscarPorCodigo(String codigo) throws PersistenciaException;

    void insertar (Especimen especimen) throws PersistenciaException;
    void actualizar (Especimen especimen) throws PersistenciaException;
    void eliminar (String codigo) throws PersistenciaException;
}
