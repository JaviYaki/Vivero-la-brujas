package org.example.examen.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//DEBEMOS LLENAR LOS DATOS AL FINAL

public class ConexionOracle {

    private static final String URL = "jdbc:oracle:thin:@<?????????>TNS_ADMIN=<ruta>";
    private static final String USUARIO = "ADMIN";
    private static final String CLAVE = "clave";

    private ConexionOracle(){

    }
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL,USUARIO,CLAVE);
    }

}
