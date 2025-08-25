package service;

import java.sql.*;

public class EliminarColumnaNombre {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3307/BarberiaElmono";
        String usuario = "root";
        String contraseña = "";

        try (Connection conexion = DriverManager.getConnection(url, usuario, contraseña)) {
            System.out.println("✅ Conexión exitosa a MySQL");

            // Verificar si la columna 'nombre' existe
            DatabaseMetaData metaData = conexion.getMetaData();
            ResultSet columnas = metaData.getColumns(null, null, "Cliente", null);

            boolean tieneNombre = false;

            while (columnas.next()) {
                String nombreColumna = columnas.getString("COLUMN_NAME");
                if (nombreColumna.equalsIgnoreCase("nombre")) {
                    tieneNombre = true;
                    break;
                }
            }

            // Si existe, eliminarla
            if (tieneNombre) {
                System.out.println("⚠️ La columna 'nombre' existe. Eliminando...");

                String sql = "ALTER TABLE Cliente DROP COLUMN nombre";
                try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
                    stmt.executeUpdate();
                    System.out.println("✅ Columna 'nombre' eliminada correctamente.");
                }
            } else {
                System.out.println("ℹ️ La columna 'nombre' no existe. No se requiere acción.");
            }

        } catch (SQLException e) {
            System.out.println("❌ Error SQL: " + e.getMessage());
        }
    }
}