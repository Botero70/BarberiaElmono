-- Script para crear la base de datos y tabla de clientes
-- Ejecutar en MySQL Workbench o línea de comandos

-- Crear la base de datos
CREATE DATABASE IF NOT EXISTS barberialemono;
USE barberialemono;

-- Crear la tabla de clientes (opcional, JPA la creará automáticamente)
CREATE TABLE IF NOT EXISTS cliente (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    telefono VARCHAR(20) NOT NULL,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Insertar algunos datos de ejemplo
INSERT INTO cliente (nombre, telefono) VALUES 
('Juan Pérez', '3001234567'),
('María García', '3109876543'),
('Carlos López', '3205551234');

-- Verificar que se creó correctamente
SELECT * FROM cliente; 