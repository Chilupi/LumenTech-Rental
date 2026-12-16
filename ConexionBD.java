package com.lumtechrental.lumtechrental.modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    private static final String URL = "jdbc:oracle:thin:@localhost:1521/xe";
    private static final String USUARIO = "DSY1102";
    private static final String CLAVE = "1234";

    public static Connection obtenerConexion() throws SQLException {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encontro el driver JDBC de Oracle", e);
        }
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
}
