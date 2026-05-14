package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3306/sena_adso";
    private static final String USER = "root";
    private static final String PASSWORD = "123456";

    public static Connection conectar() {

        Connection con = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("Conexion exitosa");

        } catch (ClassNotFoundException | SQLException e) {

            System.out.println("Error de conexion: " + e.getMessage());

        }

        return con;
    }
}