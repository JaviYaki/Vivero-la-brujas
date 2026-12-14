package org.example.examen.repository;

import org.example.examen.dao.ClienteDAO;
import org.example.examen.dao.ClienteDAOBD;
import org.example.examen.dao.EspecimenDAO;
import org.example.examen.dao.EspecimenDAOBD;
import org.example.examen.dao.PedidoDAO;
import org.example.examen.dao.PedidoDAOBD;
import org.example.examen.dao.PersistenciaException;
import org.example.examen.model.Cliente;
import org.example.examen.model.Especimen;
import org.example.examen.model.Pedido;

import java.util.ArrayList;
import java.util.List;

public class ViveroRepository {

    private final EspecimenDAO especimenDAO = new EspecimenDAOBD();
    private final ClienteDAO clienteDAO = new ClienteDAOBD();
    private final PedidoDAO pedidoDAO = new PedidoDAOBD();

    public List<Especimen> listarEspecimenes() throws PersistenciaException {
        return especimenDAO.obtenerTodos();
    }

    public List<Especimen> listarDisponibles() throws PersistenciaException{
        List <Especimen> disponibles = new ArrayList<>();
        for (Especimen e : especimenDAO.obtenerTodos()) {
            if (e.estaDisponible()) {
                disponibles.add(e);
            }
        }
        return disponibles;
    }

    public List<Especimen> filtrar(List<Especimen> lista, String texto) {
        String buscado = texto.trim().toLowerCase();
        List<Especimen> resultado = new ArrayList<>();
        for (Especimen e : lista) {
            if (e.getCodigo().toLowerCase().contains(buscado)
                    || e.getNombreCliente().toLowerCase().contains(buscado)) {
                resultado.add(e);
            }
        }
        return resultado;
    }

    public void registrarEspecimen(Especimen especimen) throws PersistenciaException {
        if (especimenDAO.buscarPorCodigo(especimen.getCodigo()) != null) {
            throw new IllegalArgumentException("Ya existe un espécimen con el código " + especimen.getCodigo() + ".");
        }
        especimenDAO.insertar(especimen);
    }

    public void modificarEspecimen(Especimen especimen) throws PersistenciaException {
        Especimen guardado = buscarExistente(especimen.getCodigo());
        if (guardado.estaEntregado()) {
            throw new IllegalArgumentException("El espécimen " + guardado.getCodigo()
                    + " ya fue entregado (último estado) y no se puede editar.");
        }
        especimenDAO.actualizar(especimen);
    }

    public void eliminarEspecimen(String codigo) throws PersistenciaException {
        Especimen guardado = buscarExistente(codigo);
        if (guardado.estaEntregado()) {
            throw new IllegalArgumentException("El espécimen " + codigo
                    + " ya fue entregado (último estado) y no se puede eliminar.");
        }
        if (!guardado.estaDisponible()) {
            throw new IllegalArgumentException("El espécimen " + codigo + " está en el pedido #"
                    + guardado.getPedido().getId() + " y no se puede eliminar.");
        }
        especimenDAO.eliminar(codigo);
    }

    private Especimen buscarExistente(String codigo) throws PersistenciaException {
        Especimen guardado = especimenDAO.buscarPorCodigo(codigo);
        if (guardado == null) {
            throw new IllegalArgumentException("No existe un espécimen con el código " + codigo + ".");
        }
        return guardado;
    }

    public Cliente buscarCliente(String rut) throws PersistenciaException {
        return clienteDAO.buscarPorRut(rut.trim().toUpperCase());
    }

    public Cliente obtenerORegistrarCliente(Cliente cliente) throws PersistenciaException {
        Cliente existente = clienteDAO.buscarPorRut(cliente.getRut());
        if (existente != null) {
            return existente;
        }
        clienteDAO.insertar(cliente);
        return cliente;
    }

    public List<Pedido> listarPedidos() throws PersistenciaException {
        return pedidoDAO.obtenerTodos();
    }

    public Pedido registrarPedido(Cliente cliente, List<Especimen> especimenes) throws PersistenciaException {
        if (especimenes.isEmpty()) {
            throw new IllegalArgumentException("Agrega al menos un espécimen a la venta.");
        }
        Cliente guardado = obtenerORegistrarCliente(cliente);
        Pedido pedido = new Pedido(guardado);
        for (Especimen e : especimenes) {
            pedido.agregarEspecimen(e);
        }
        pedidoDAO.insertar(pedido);
        return pedido;
    }

    public void avanzarEstado(Pedido pedido) throws PersistenciaException {
        String anterior = pedido.getEstado();
        pedido.avanzarEstado();
        try {
            pedidoDAO.cambiarEstado(pedido);
        } catch (PersistenciaException e) {
            pedido.setEstado(anterior);   // si no se pudo guardar, queda como estaba
            throw e;
        }
    }

}
