package org.example.examen.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//DEBEMOS LLENAR LOS DATOS AL FINAL

public class ConexionOracle {

    private static final String URL = "jdbc:oracle:thin:@easx666lhig0bwd3_low?TNS_ADMIN=C:/Wallet_EASX666LHIG0BWD3";
    private static final String USUARIO = "ADMIN";
    private static final String CLAVE = "Papapitufo123";

    private ConexionOracle(){

    }
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL,USUARIO,CLAVE);
    }

}
