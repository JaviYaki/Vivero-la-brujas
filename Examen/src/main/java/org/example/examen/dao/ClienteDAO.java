package org.example.examen.dao;

import org.example.examen.model.Cliente;

public interface ClienteDAO {

    Cliente buscarPorRut(String rut) throws PersistenciaException;

    void insertar(Cliente cliente) throws PersistenciaException;

}
