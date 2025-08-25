package service;

import java.sql.*;

public class BasesDeDatos {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3307/BarberiaElmono";
        String usuario = "root";
        String contraseña = "";

        try {
            Connection conexion = DriverManager.getConnection(url, usuario, contraseña);
            System.out.println("✅ Conexión exitosa a MySQL");

            String sql = "INSERT INTO Cliente (nombre, telefono) VALUES (?, ?)";

            String nombre = "";
            String telefono = "";


            PreparedStatement stmt = conexion.prepareStatement(sql);
            stmt.setString(1, nombre);
            stmt.setString(2, telefono);



            int filasInsertadas = stmt.executeUpdate();
            if (filasInsertadas > 0) {
                System.out.println("✅ Cliente agregado correctamente.");
                System.out.println("🔧 Ejecutando método actualizar con nombre: " + nombre);
            }

            System.out.println("🔄 Filas actualizadas: " + filasInsertadas);


            conexion.close();
        } catch (SQLException e) {
            System.out.println("❌ Error al conectar: " + e.getMessage());






        }
    }
}