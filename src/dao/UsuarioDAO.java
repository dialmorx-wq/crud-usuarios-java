package dao;

import conexion.ConexionBD;
import modelo.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {

    Connection con;

    public void insertarUsuario(Usuario usuario) {

        String sql = "INSERT INTO usuarios(nombre, correo, edad) VALUES (?, ?, ?)";

        try {

            con = ConexionBD.conectar();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getCorreo());
            ps.setInt(3, usuario.getEdad());

            ps.executeUpdate();

            System.out.println("Usuario insertado correctamente");

        } catch (SQLException e) {

            System.out.println("Error al insertar: " + e.getMessage());

        }
    }

    public void listarUsuarios() {

        String sql = "SELECT * FROM usuarios";

        try {

            con = ConexionBD.conectar();

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Nombre: " + rs.getString("nombre"));
                System.out.println("Correo: " + rs.getString("correo"));
                System.out.println("Edad: " + rs.getInt("edad"));
                System.out.println("-----------------------");
            }

        } catch (SQLException e) {

            System.out.println("Error al listar: " + e.getMessage());

        }
    }

    public void actualizarUsuario(int id, String nuevoNombre) {

        String sql = "UPDATE usuarios SET nombre = ? WHERE id = ?";

        try {

            con = ConexionBD.conectar();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, nuevoNombre);
            ps.setInt(2, id);

            ps.executeUpdate();

            System.out.println("Usuario actualizado");

        } catch (SQLException e) {

            System.out.println("Error al actualizar: " + e.getMessage());

        }
    }

    public void eliminarUsuario(int id) {

        String sql = "DELETE FROM usuarios WHERE id = ?";

        try {

            con = ConexionBD.conectar();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Usuario eliminado");

        } catch (SQLException e) {

            System.out.println("Error al eliminar: " + e.getMessage());

        }
    }
}