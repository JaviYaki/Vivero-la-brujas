package org.example.examen.dao;

import org.example.examen.conexion.ConexionOracle;
import org.example.examen.model.Cliente;
import org.example.examen.model.Especimen;
import org.example.examen.model.Pedido;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAOBD implements PedidoDAO {

    private static final String SQL_OBTENER_TODOS =
            "SELECT p.id_pedido, p.fecha_pedido, p.estado, c.rut, c.nombre, c.telefono "
            + " FROM pedido p JOIN cliente c ON c.rut = p.rut_cliente "
            + " ORDER BY p.id_pedido DESC";

    private static final String SQL_INSERTAR =
            "INSERT INTO pedido (rut_cliente, fecha_pedido, estado) VALUES (?,?,?)";

    private static final String SQL_ASIGNAR_ESPECIMEN =
            "UPDATE especimen SET id_pedido = ? WHERE codigo = ?";

    private static final String SQL_CAMBIAR_ESTADO =
            "UPDATE pedido SET estado = ? WHERE id_pedido = ?";

    @Override
    public List<Pedido> obtenerTodos() throws PersistenciaException {
        List<Pedido> pedidos = new ArrayList<>();
        try (Connection con = ConexionOracle.getConnection();
             PreparedStatement ps = con.prepareStatement(SQL_OBTENER_TODOS);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Cliente cliente = new Cliente(rs.getString("rut"), rs.getString("nombre"), rs.getString("telefono"));
                Pedido pedido = new Pedido(cliente);
                pedido.setId(rs.getInt("id_pedido"));
                pedido.setFecha(rs.getDate("fecha_pedido").toLocalDate());
                pedido.setEstado(rs.getString("estado"));
                pedidos.add(pedido);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible leer los pedidos: " + e.getMessage(), e);
        }

        //Se agrega cada espécimen al pedido al que pertenece
        List<Especimen> especimenes = new EspecimenDAOBD().obtenerTodos();
        for (Pedido pedido : pedidos) {
            for (Especimen e : especimenes) {
                if (e.getPedido() != null && e.getPedido().getId() == pedido.getId()) {
                    pedido.agregarEspecimen(e);
                }
            }
        }
        return pedidos;
    }

    @Override
    public void insertar(Pedido pedido) throws PersistenciaException {
        try (Connection con = ConexionOracle.getConnection()) {
            con.setAutoCommit(false);
            try (PreparedStatement ps = con.prepareStatement(SQL_INSERTAR, new String[] {"ID_PEDIDO"})) {
                ps.setString(1, pedido.getCliente().getRut());
                ps.setDate(2, Date.valueOf(pedido.getFecha()));
                ps.setString(3, pedido.getEstado());
                ps.executeUpdate();

                try (ResultSet claves = ps.getGeneratedKeys()) {
                    if (claves.next()) {
                        pedido.setId(claves.getInt(1));
                    }
                }
                try (PreparedStatement ps2 = con.prepareStatement(SQL_ASIGNAR_ESPECIMEN)) {
                    for (Especimen e : pedido.getEspecimenes()) {
                        ps2.setInt(1, pedido.getId());
                        ps2.setString(2, e.getCodigo());
                        ps2.executeUpdate();
                    }
                }
                con.commit();
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible registrar el pedido: " + e.getMessage(), e);
        }
    }

    public void cambiarEstado(Pedido pedido) throws PersistenciaException {
        try (Connection con = ConexionOracle.getConnection();
             PreparedStatement ps = con.prepareStatement(SQL_CAMBIAR_ESTADO)) {

            ps.setString(1, pedido.getEstado());
            ps.setInt(2, pedido.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible cambiar el estado del pedido" + e.getMessage(), e);
        }
    }
}
