package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    private static final String URL = "jdbc:sqlite:factura.db"; // o el nombre que uses

    public static Connection getConexion() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}

