package service;

import java.sql.*;

public class EliminarCliente {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3307/BarberiaElMono";
        String usuario = "root";
        String contrasena = "";

        // Nombre del Cliente a eliminar
        String nombre = "Juan Camilo";

        try (Connection conexion = DriverManager.getConnection(url, usuario, contrasena)) {
            System.out.println("✅ Conexión exitosa a MySQL");

            // Consulta SQL para eliminar
            String sql = "DELETE FROM Cliente WHERE nombre = ?";

            try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
                stmt.setString(1, nombre);

                int filasEliminadas = stmt.executeUpdate();
                if (filasEliminadas > 0) {
                    System.out.println("🗑️ Cliente eliminado correctamente.");
                } else {
                    System.out.println("⚠️ No se encontró ningún Cliente con ese nombre.");
                }
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al eliminar el Cliente: " + e.getMessage());
        }
    }
}