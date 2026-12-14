package cl.duoc.demaciahmangastore.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class ConexionDMS {

    private static final String URL = "jdbc:mysql://localhost:3306/demaciahmangastore";
    private static final String USUARIO = "root";
    private static final String CLAVE = "system";

    private ConexionDMS() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }

    public static void cerrar(Connection con) throws SQLException{
        if (con != null) {
            try {
                con.close();
            }catch (SQLException e) {
                throw new SQLException(e.getMessage());
            }
        }
    }
}
