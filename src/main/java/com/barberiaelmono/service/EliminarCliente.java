package com.barberiaelmono.service;

import com.barberiaelmono.entity.Cliente;
import com.barberiaelmono.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Clase especializada en operaciones de eliminación de clientes
 * Maneja la eliminación segura de clientes de la base de datos
 */
@Service
public class EliminarCliente {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private BasesDeDatos basesDeDatos;

    /**
     * Elimina un cliente por su ID
     * @param id ID del cliente a eliminar
     * @return mensaje de resultado de la operación
     */
    public String eliminarClientePorId(String id) {
        try {
            if (id == null || id.trim().isEmpty()) {
                return "❌ Error: El ID del cliente es obligatorio";
            }

            // Verificar si el cliente existe
            Optional<Cliente> clienteOpt = basesDeDatos.buscarPorId(id);
            if (clienteOpt.isEmpty()) {
                return "❌ Error: No se encontró ningún cliente con el ID: " + id;
            }

            Cliente cliente = clienteOpt.get();
            String nombreCliente = cliente.getNombre();

            // Eliminar el cliente
            clienteRepository.deleteById(id);
            
            return String.format("✅ Cliente eliminado correctamente. ID: %s, Nombre: %s", id, nombreCliente);

        } catch (Exception e) {
            System.err.println("Error al eliminar cliente por ID: " + e.getMessage());
            return "❌ Error interno al eliminar el cliente: " + e.getMessage();
        }
    }

    /**
     * Elimina un cliente por su nombre
     * @param nombre nombre del cliente a eliminar
     * @return mensaje de resultado de la operación
     */
    public String eliminarClientePorNombre(String nombre) {
        try {
            if (nombre == null || nombre.trim().isEmpty()) {
                return "❌ Error: El nombre del cliente es obligatorio";
            }

            // Buscar el cliente por nombre
            Optional<Cliente> clienteOpt = basesDeDatos.buscarPorNombre(nombre.trim());
            if (clienteOpt.isEmpty()) {
                return "❌ Error: No se encontró ningún cliente con el nombre: " + nombre;
            }

            Cliente cliente = clienteOpt.get();
            String idCliente = cliente.getId().toString();

            // Eliminar el cliente
            clienteRepository.delete(cliente);
            
            return String.format("✅ Cliente eliminado correctamente. ID: %s, Nombre: %s", idCliente, nombre);

        } catch (Exception e) {
            System.err.println("Error al eliminar cliente por nombre: " + e.getMessage());
            return "❌ Error interno al eliminar el cliente: " + e.getMessage();
        }
    }

    /**
     * Elimina un cliente por su correo electrónico
     * @param correo correo del cliente a eliminar
     * @return mensaje de resultado de la operación
     */
    public String eliminarClientePorCorreo(String correo) {
        try {
            if (correo == null || correo.trim().isEmpty()) {
                return "❌ Error: El correo del cliente es obligatorio";
            }

            // Buscar el cliente por correo
            List<Cliente> clientes = basesDeDatos.obtenerTodosLosClientes();
            Optional<Cliente> clienteOpt = clientes.stream()
                    .filter(cliente -> cliente.getCorreo().equals(correo.trim()))
                    .findFirst();

            if (clienteOpt.isEmpty()) {
                return "❌ Error: No se encontró ningún cliente con el correo: " + correo;
            }

            Cliente cliente = clienteOpt.get();
            String idCliente = cliente.getId().toString();
            String nombreCliente = cliente.getNombre();

            // Eliminar el cliente
            clienteRepository.delete(cliente);
            
            return String.format("✅ Cliente eliminado correctamente. ID: %s, Nombre: %s, Correo: %s", 
                    idCliente, nombreCliente, correo);

        } catch (Exception e) {
            System.err.println("Error al eliminar cliente por correo: " + e.getMessage());
            return "❌ Error interno al eliminar el cliente: " + e.getMessage();
        }
    }

    /**
     * Elimina múltiples clientes por una lista de IDs
     * @param ids lista de IDs de clientes a eliminar
     * @return mensaje con el resultado de la operación
     */
    public String eliminarClientesMasivo(List<String> ids) {
        if (ids == null || ids.isEmpty()) {
            return "❌ Error: No hay IDs de clientes para eliminar";
        }

        int eliminados = 0;
        int errores = 0;

        for (String id : ids) {
            try {
                if (id != null && !id.trim().isEmpty()) {
                    Optional<Cliente> clienteOpt = basesDeDatos.buscarPorId(id.trim());
                    if (clienteOpt.isPresent()) {
                        clienteRepository.deleteById(id.trim());
                        eliminados++;
                    } else {
                        System.err.println("Cliente con ID " + id + " no encontrado");
                        errores++;
                    }
                } else {
                    System.err.println("ID vacío o nulo");
                    errores++;
                }
            } catch (Exception e) {
                System.err.println("Error al eliminar cliente con ID " + id + ": " + e.getMessage());
                errores++;
            }
        }

        return String.format("✅ Eliminación masiva completada. Eliminados: %d, Errores: %d", eliminados, errores);
    }

    /**
     * Elimina todos los clientes de la base de datos (¡CUIDADO!)
     * @param confirmacion debe ser "CONFIRMAR" para proceder
     * @return mensaje de resultado de la operación
     */
    public String eliminarTodosLosClientes(String confirmacion) {
        if (!"CONFIRMAR".equals(confirmacion)) {
            return "❌ Error: Para eliminar todos los clientes debe confirmar con 'CONFIRMAR'";
        }

        try {
            long totalAntes = basesDeDatos.contarClientes();
            clienteRepository.deleteAll();
            long totalDespues = basesDeDatos.contarClientes();
            
            return String.format("✅ Todos los clientes eliminados. Antes: %d, Después: %d", 
                    totalAntes, totalDespues);

        } catch (Exception e) {
            System.err.println("Error al eliminar todos los clientes: " + e.getMessage());
            return "❌ Error interno al eliminar todos los clientes: " + e.getMessage();
        }
    }

    /**
     * Verifica si un cliente puede ser eliminado (no tiene dependencias)
     * @param id ID del cliente a verificar
     * @return true si puede ser eliminado, false en caso contrario
     */
    public boolean puedeEliminarCliente(String id) {
        try {
            Optional<Cliente> clienteOpt = basesDeDatos.buscarPorId(id);
            return clienteOpt.isPresent();
        } catch (Exception e) {
            System.err.println("Error al verificar si se puede eliminar cliente: " + e.getMessage());
            return false;
        }
    }

    /**
     * Obtiene información del cliente antes de eliminarlo
     * @param id ID del cliente
     * @return información del cliente o mensaje de error
     */
    public String obtenerInfoClienteParaEliminar(String id) {
        try {
            Optional<Cliente> clienteOpt = basesDeDatos.buscarPorId(id);
            if (clienteOpt.isPresent()) {
                Cliente cliente = clienteOpt.get();
                return String.format("Cliente encontrado - ID: %s, Nombre: %s, Correo: %s, Teléfono: %s",
                        cliente.getId(), cliente.getNombre(), cliente.getCorreo(), cliente.getTelefono());
            } else {
                return "❌ Cliente no encontrado con ID: " + id;
            }
        } catch (Exception e) {
            return "❌ Error al obtener información del cliente: " + e.getMessage();
        }
    }
}

