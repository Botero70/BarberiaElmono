package service;

import java.sql.*;

public class InsertarCliente {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3307/BarberiaElmono";
        String usuario = "root";
        String contraseña = "";

        // Datos del Cliente a insertar
        String nombre = "Juan Camilo";
        String telefono = "3124567890";

        try (Connection conexion = DriverManager.getConnection(url, usuario, contraseña)) {
            System.out.println("✅ Conexión exitosa a MySQL");

            // Consulta SQL para insertar
            String sql = "INSERT INTO Cliente (nombre, telefono) VALUES (?, ?)";
            try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
                stmt.setString(1, nombre);
                stmt.setString(2, telefono);

                int filasInsertadas = stmt.executeUpdate();
                if (filasInsertadas > 0) {
                    System.out.println("✅ Cliente agregado correctamente.");
                } else {
                    System.out.println("⚠️ No se pudo agregar el Cliente.");
                }
            }

        } catch (SQLException e) {
            System.out.println("❌ Error SQL: " + e.getMessage());
        }
    }
}