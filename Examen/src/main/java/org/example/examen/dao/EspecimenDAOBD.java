package org.example.examen.dao;

import org.example.examen.model.Especimen;

import java.sql.PreparedStatement;
import java.sql.SQLException;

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
                    "da_flor, apta_interior, da_fruto, color_hoja, tipo_raiz " +
                    "tiene_espinas, cerco_vivo, tipo, codigo)" +
                    "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

    private static final String SQL_ACTUALIZAR =
            "UPDATE especimen SET nombre_cientifico = ?, altura_cm = ?, estacion = ?, fecha = ?, nativo = ?, " +
                    "da_flor = ?, apta_interior = ?, da_fruto = ?, color_hoja = ?, tipo_raiz = ?, " +
                    "tiene_espina = ?, cerco_vivo = ? " +
                    "WHERE codigo = ?";

    private static String SQL_ELIMINAR = "DELETE FROM especimen WHERE codigo = ?";


    private void asignarDatos(PreparedStatement ps, Especimen e) throws SQLException {

    }



}
