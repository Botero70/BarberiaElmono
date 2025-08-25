package service;

import java.sql.*;

public class VerificarYAgregarColumna {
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
                System.out.println("📌 Columna encontrada: " + nombreColumna);

                if (nombreColumna.equalsIgnoreCase("nombre")) {
                    tieneNombre = true;
                }
            }

            // Si no existe, agregarla
            if (!tieneNombre) {
                System.out.println("⚠️ La columna 'nombre' no existe. Agregando...");

                String sql = "ALTER TABLE Cliente ADD nombre VARCHAR(100) NOT NULL";
                try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
                    stmt.executeUpdate();
                    System.out.println("✅ Columna 'nombre' agregada correctamente.");
                }
            } else {
                System.out.println("✅ La columna 'nombre' ya existe.");
            }

        } catch (SQLException e) {
            System.out.println("❌ Error SQL: " + e.getMessage());
        }
    }
}