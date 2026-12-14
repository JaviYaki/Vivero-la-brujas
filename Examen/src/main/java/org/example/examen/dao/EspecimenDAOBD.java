package org.example.examen.dao;

import org.example.examen.conexion.ConexionOracle;
import org.example.examen.model.*;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EspecimenDAOBD implements EspecimenDAO{

    private static final String SQL_OBTENER_TODOS =
            "SELECT e.*, p.estado, p.fecha_pedido, c.rut, c.nombre, c.telefono "
                    + " FROM especimen e"
                    + " LEFT JOIN pedido p ON p.id_pedido = e.id_pedido "
                    + " LEFT JOIN cliente c ON c.rut = p.rut_cliente "
                    + " ORDER BY e.codigo";

    private static final String SQL_BUSCAR_POR_CODIGO =
            " SELECT e.*, p.estado, p.fecha_pedido, c.rut, c.nombre, c.telefono "
                    + " FROM especimen e"
                    + " LEFT JOIN pedido p ON p.id_pedido = e.id_pedido "
                    + " LEFT JOIN cliente c ON c.rut = p.rut_cliente "
                    + "WHERE e.codigo = ?";

    private static final String SQL_INSERTAR =
            " INSERT INTO especimen (nombre_cientifico, altura_cm, estacion, fecha, nativo, " +
                    "da_flor, apta_interior, da_fruto, color_hoja, tipo_raiz, " +
                    "tiene_espinas, cerco_vivo, tipo, codigo)" +
                    "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

    private static final String SQL_ACTUALIZAR =
            "UPDATE especimen SET nombre_cientifico = ?, altura_cm = ?, estacion = ?, fecha = ?, nativo = ?, " +
                    "da_flor = ?, apta_interior = ?, da_fruto = ?, color_hoja = ?, tipo_raiz = ?, " +
                    "tiene_espinas = ?, cerco_vivo = ? " +
                    "WHERE codigo = ?";

    private static String SQL_ELIMINAR = "DELETE FROM especimen WHERE codigo = ?";


    private void asignarDatos(PreparedStatement ps, Especimen e) throws SQLException {
        ps.setString(1, e.getNombreCientifico());
        ps.setInt(2, e.getAlturaCm());
        ps.setString(3, e.getEstacion());
        ps.setDate(4, Date.valueOf(e.getFecha()));
        ps.setInt(5, e.isNativo() ? 1 : 0);

        for (int i = 6; i <= 12; i++) {
            ps.setNull(i, Types.VARCHAR);
        }

        if (e instanceof PlantaOrnamental planta) {
            ps.setInt(6, planta.isDaFlor() ? 1 : 0);
            ps.setInt(7, planta.isAptaInterior() ? 1 : 0);
        } else if (e instanceof Arbol arbol) {
            ps.setInt(8, arbol.isDaFruto() ? 1 : 0);
            ps.setString(9, arbol.getColorHoja());
            ps.setString(10, arbol.getTipoRaiz());
        } else if (e instanceof Arbusto arbusto) {
            ps.setInt(11, arbusto.isTieneEspinas() ? 1 : 0);
            ps.setInt(12, arbusto.isCercoVivo() ? 1 : 0);
        }
    }

    private Especimen crearEspecimenDesdeFila(ResultSet rs) throws SQLException {
        String tipo = rs.getString("tipo");
        String codigo = rs.getString("codigo");
        String nombre = rs.getString("nombre_cientifico");
        int altura = rs.getInt("altura_cm");
        String estacion = rs.getString("estacion");
        LocalDate fecha = rs.getDate("fecha").toLocalDate();
        boolean nativo = rs.getInt("nativo") == 1;
        Especimen especimen;

        if (PlantaOrnamental.TIPO.equals(tipo)){
            especimen = new PlantaOrnamental(codigo, nombre, altura, estacion,fecha,nativo,
                    rs.getInt("da_flor") == 1, rs.getInt("apta_interior") == 1);
        } else if (Arbol.TIPO.equals(tipo)) {
            especimen = new Arbol(codigo, nombre, altura, estacion, fecha, nativo,
            rs.getInt("da_fruto") == 1, rs.getString("color_hoja"), rs.getString("tipo_raiz"));
        } else if (Arbusto.TIPO.equals(tipo)) {
            especimen = new Arbusto(codigo, nombre, altura, estacion, fecha, nativo,
                    rs.getInt("tiene_espinas") == 1, rs.getInt("cerco_vivo") == 1);
        }else {
            throw new SQLException("Tipo de especimen desconocido en la base: "+ tipo);
        }

        int idPedido = rs.getInt("id_pedido");
        if (idPedido != 0) {
            Cliente cliente = new Cliente(rs.getString("rut"), rs.getString("nombre"), rs.getString("telefono"));
            Pedido pedido =  new Pedido(cliente);
            pedido.setId(idPedido);
            pedido.setEstado(rs.getString("estado"));
            pedido.setFecha(rs.getDate("fecha_pedido").toLocalDate());
            especimen.setPedido(pedido);
        }
        return especimen;
    }


    @Override
    public List<Especimen> obtenerTodos() throws PersistenciaException {
        List<Especimen> lista = new ArrayList<>();
        try (Connection con = ConexionOracle.getConnection();
        PreparedStatement ps = con.prepareStatement(SQL_OBTENER_TODOS);
        ResultSet rs = ps.executeQuery()) {
            while(rs.next()) {
                lista.add(crearEspecimenDesdeFila(rs));
            }
            return lista;
        }catch (SQLException e) {
            throw new PersistenciaException("No fue posible leer los especimenes: " + e.getMessage(), e);
        }catch (IllegalArgumentException e){
            throw new PersistenciaException("La base de datos contiene ddatos invalidos: " + e.getMessage(), e);
        }
    }

    @Override
    public Especimen buscarPorCodigo(String codigo) throws PersistenciaException {
        try (Connection con = ConexionOracle.getConnection();
        PreparedStatement ps = con.prepareStatement(SQL_BUSCAR_POR_CODIGO)) {

            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return crearEspecimenDesdeFila(rs);
                }
                return null;
            }

        }catch (SQLException e) {
            throw new PersistenciaException("No fue posible buscar el especimen: " + e.getMessage(), e);
        }
    }

    @Override
    public void insertar(Especimen especimen) throws PersistenciaException {
        try (Connection con = ConexionOracle.getConnection();
             PreparedStatement ps = con.prepareStatement(SQL_INSERTAR)) {

                 asignarDatos(ps, especimen);
                 ps.setString(13, especimen.getTipo());
                 ps.setString(14, especimen.getCodigo());
                 ps.executeUpdate();
        } catch (Exception e) {
            throw new PersistenciaException("No fue posible registrar el especimen: " + e.getMessage(), e);
        }
    }

    @Override
    public void actualizar(Especimen especimen) throws PersistenciaException {
        try (Connection con = ConexionOracle.getConnection();
             PreparedStatement ps = con.prepareStatement(SQL_ACTUALIZAR)) {

                 asignarDatos(ps, especimen);
                 ps.setString(13, especimen.getCodigo());
                 ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible modificar el especimen: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(String codigo) throws PersistenciaException {
        try (Connection con = ConexionOracle.getConnection();
             PreparedStatement ps = con.prepareStatement(SQL_ELIMINAR)) {

            ps.setString(1, codigo);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible eliminar el especimen: " + e.getMessage(), e);
        }
    }
}
