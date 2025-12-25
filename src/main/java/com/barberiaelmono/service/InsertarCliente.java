package com.barberiaelmono.service;

import com.barberiaelmono.entity.Cliente;
import com.barberiaelmono.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Clase especializada en operaciones de inserción de clientes
 * Maneja la creación y registro de nuevos clientes en la base de datos
 */
@Service
public class InsertarCliente {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private BasesDeDatos basesDeDatos;

    /**
     * Inserta un nuevo cliente en la base de datos
     * @param nombre nombre del cliente
     * @param correo correo electrónico del cliente
     * @param contraseña contraseña del cliente
     * @param telefono teléfono del cliente (opcional)
     * @return mensaje de resultado de la operación
     */
    public String insertarCliente(String nombre, String correo, String contraseña, String telefono) {
        try {
            // Validar que los campos obligatorios no estén vacíos
            if (nombre == null || nombre.trim().isEmpty()) {
                return "❌ Error: El nombre es obligatorio";
            }
            if (correo == null || correo.trim().isEmpty()) {
                return "❌ Error: El correo es obligatorio";
            }
            if (contraseña == null || contraseña.trim().isEmpty()) {
                return "❌ Error: La contraseña es obligatoria";
            }

            // Verificar si ya existe un cliente con ese correo
            if (basesDeDatos.existeClienteConCorreo(correo)) {
                return "❌ Error: Ya existe un cliente con ese correo electrónico";
            }

            // Crear el nuevo cliente
            Cliente nuevoCliente = new Cliente();
            nuevoCliente.setNombre(nombre.trim());
            nuevoCliente.setCorreo(correo.trim());
            nuevoCliente.setContraseña(contraseña);
            if (telefono != null && !telefono.trim().isEmpty()) {
                nuevoCliente.setTelefono(telefono.trim());
            }

            // Guardar en la base de datos
            Cliente clienteGuardado = clienteRepository.save(nuevoCliente);
            
            return String.format("✅ Cliente insertado correctamente. ID: %s, Nombre: %s", 
                    clienteGuardado.getId(), clienteGuardado.getNombre());

        } catch (Exception e) {
            System.err.println("Error al insertar cliente: " + e.getMessage());
            return "❌ Error interno al insertar el cliente: " + e.getMessage();
        }
    }

    /**
     * Inserta un cliente con datos mínimos (solo nombre, correo y contraseña)
     * @param nombre nombre del cliente
     * @param correo correo electrónico del cliente
     * @param contraseña contraseña del cliente
     * @return mensaje de resultado de la operación
     */
    public String insertarClienteBasico(String nombre, String correo, String contraseña) {
        return insertarCliente(nombre, correo, contraseña, null);
    }

    /**
     * Inserta múltiples clientes desde una lista
     * @param clientes lista de clientes a insertar
     * @return mensaje con el resultado de la operación
     */
    public String insertarClientesMasivo(java.util.List<Cliente> clientes) {
        if (clientes == null || clientes.isEmpty()) {
            return "❌ Error: No hay clientes para insertar";
        }

        int insertados = 0;
        int errores = 0;

        for (Cliente cliente : clientes) {
            try {
                if (cliente.getNombre() != null && cliente.getCorreo() != null && cliente.getContraseña() != null) {
                    if (!basesDeDatos.existeClienteConCorreo(cliente.getCorreo())) {
                        clienteRepository.save(cliente);
                        insertados++;
                    } else {
                        System.err.println("Cliente con correo " + cliente.getCorreo() + " ya existe");
                        errores++;
                    }
                } else {
                    System.err.println("Cliente con datos incompletos: " + cliente);
                    errores++;
                }
            } catch (Exception e) {
                System.err.println("Error al insertar cliente: " + e.getMessage());
                errores++;
            }
        }

        return String.format("✅ Inserción masiva completada. Insertados: %d, Errores: %d", insertados, errores);
    }

    /**
     * Valida los datos de un cliente antes de insertarlo
     * @param nombre nombre del cliente
     * @param correo correo del cliente
     * @param contraseña contraseña del cliente
     * @return true si los datos son válidos, false en caso contrario
     */
    public boolean validarDatosCliente(String nombre, String correo, String contraseña) {
        if (nombre == null || nombre.trim().length() < 2) {
            return false;
        }
        if (correo == null || !correo.contains("@") || correo.trim().length() < 5) {
            return false;
        }
        if (contraseña == null || contraseña.length() < 6) {
            return false;
        }
        return true;
    }

    /**
     * Obtiene estadísticas de inserción
     * @return mensaje con estadísticas
     */
    public String obtenerEstadisticasInsercion() {
        long totalClientes = basesDeDatos.contarClientes();
        return String.format("📊 Estadísticas: Total de clientes en la base de datos: %d", totalClientes);
    }
}

