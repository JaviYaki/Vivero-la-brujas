package org.example.examen.dao;

import org.example.examen.model.Pedido;

import java.util.List;

public interface PedidoDAO {

    List<Pedido> obtenerTodos() throws PersistenciaException;

    void insertar(Pedido pedido) throws PersistenciaException;

    void cambiarEstado(Pedido pedido) throws PersistenciaException;
}
