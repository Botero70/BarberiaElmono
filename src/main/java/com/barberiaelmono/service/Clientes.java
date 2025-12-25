package com.barberiaelmono.service;

import com.barberiaelmono.dto.ClienteDTO;
import com.barberiaelmono.entity.Cliente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Clase principal para operaciones generales de clientes
 * Coordina las operaciones entre los diferentes servicios especializados
 */
@Service
public class Clientes {

    @Autowired
    private BasesDeDatos basesDeDatos;

    @Autowired
    private InsertarCliente insertarCliente;

    @Autowired
    private EliminarCliente eliminarCliente;

    @Autowired
    private ActualizarCliente actualizarCliente;

    /**
     * Obtiene todos los clientes convertidos a DTO
     * @return lista de ClienteDTO
     */
    public List<ClienteDTO> obtenerTodosLosClientes() {
        try {
            return basesDeDatos.obtenerTodosLosClientes().stream()
                    .map(ClienteDTO::desdeEntidad)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            System.err.println("Error al obtener todos los clientes: " + e.getMessage());
            return List.of();
        }
    }

    /**
     * Obtiene un cliente por su ID
     * @param id ID del cliente
     * @return ClienteDTO o null si no existe
     */
    public ClienteDTO obtenerClientePorId(String id) {
        try {
            Optional<Cliente> clienteOpt = basesDeDatos.buscarPorId(id);
            return clienteOpt.map(ClienteDTO::desdeEntidad).orElse(null);
        } catch (Exception e) {
            System.err.println("Error al obtener cliente por ID: " + e.getMessage());
            return null;
        }
    }

    /**
     * Obtiene un cliente por su nombre
     * @param nombre nombre del cliente
     * @return ClienteDTO o null si no existe
     */
    public ClienteDTO obtenerClientePorNombre(String nombre) {
        try {
            Optional<Cliente> clienteOpt = basesDeDatos.buscarPorNombre(nombre);
            return clienteOpt.map(ClienteDTO::desdeEntidad).orElse(null);
        } catch (Exception e) {
            System.err.println("Error al obtener cliente por nombre: " + e.getMessage());
            return null;
        }
    }

    /**
     * Obtiene un cliente por su correo
     * @param correo correo del cliente
     * @return ClienteDTO o null si no existe
     */
    public ClienteDTO obtenerClientePorCorreo(String correo) {
        try {
            List<Cliente> clientes = basesDeDatos.obtenerTodosLosClientes();
            Optional<Cliente> clienteOpt = clientes.stream()
                    .filter(cliente -> cliente.getCorreo().equals(correo))
                    .findFirst();
            return clienteOpt.map(ClienteDTO::desdeEntidad).orElse(null);
        } catch (Exception e) {
            System.err.println("Error al obtener cliente por correo: " + e.getMessage());
            return null;
        }
    }

    /**
     * Registra un nuevo cliente
     * @param dto DTO con los datos del cliente
     * @return mensaje de resultado
     */
    public String registrarCliente(ClienteDTO dto) {
        if (dto == null) {
            return "❌ Error: Los datos del cliente son obligatorios";
        }
        return insertarCliente.insertarCliente(
                dto.getNombre(), 
                dto.getCorreo(), 
                dto.getContraseña(), 
                dto.getTelefono()
        );
    }

    /**
     * Actualiza un cliente existente
     * @param id ID del cliente a actualizar
     * @param dto DTO con los nuevos datos
     * @return mensaje de resultado
     */
    public String actualizarCliente(String id, ClienteDTO dto) {
        if (dto == null) {
            return "❌ Error: Los datos del cliente son obligatorios";
        }
        return actualizarCliente.actualizar(id, dto.getNombre(), dto.getTelefono());
    }

    /**
     * Elimina un cliente por su ID
     * @param id ID del cliente a eliminar
     * @return mensaje de resultado
     */
    public String eliminarCliente(String id) {
        return eliminarCliente.eliminarClientePorId(id);
    }

    /**
     * Busca clientes por nombre (búsqueda parcial)
     * @param nombreParcial parte del nombre a buscar
     * @return lista de clientes que coinciden
     */
    public List<ClienteDTO> buscarClientesPorNombre(String nombreParcial) {
        try {
            if (nombreParcial == null || nombreParcial.trim().isEmpty()) {
                return obtenerTodosLosClientes();
            }

            return basesDeDatos.obtenerTodosLosClientes().stream()
                    .filter(cliente -> cliente.getNombre().toLowerCase()
                            .contains(nombreParcial.toLowerCase()))
                    .map(ClienteDTO::desdeEntidad)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            System.err.println("Error al buscar clientes por nombre: " + e.getMessage());
            return List.of();
        }
    }

    /**
     * Obtiene estadísticas generales de clientes
     * @return mensaje con estadísticas
     */
    public String obtenerEstadisticas() {
        try {
            long totalClientes = basesDeDatos.contarClientes();
            boolean conexionActiva = basesDeDatos.verificarConexion();
            
            return String.format("📊 Estadísticas de Clientes:\n" +
                    "• Total de clientes: %d\n" +
                    "• Conexión a BD: %s\n" +
                    "• Estado: %s",
                    totalClientes,
                    conexionActiva ? "✅ Activa" : "❌ Inactiva",
                    conexionActiva ? "Operativo" : "Con problemas");
        } catch (Exception e) {
            return "❌ Error al obtener estadísticas: " + e.getMessage();
        }
    }

    /**
     * Verifica si un cliente existe por su ID
     * @param id ID del cliente
     * @return true si existe, false en caso contrario
     */
    public boolean existeCliente(String id) {
        try {
            return basesDeDatos.buscarPorId(id).isPresent();
        } catch (Exception e) {
            System.err.println("Error al verificar existencia del cliente: " + e.getMessage());
            return false;
        }
    }

    /**
     * Obtiene el número total de clientes
     * @return número total de clientes
     */
    public long contarClientes() {
        return basesDeDatos.contarClientes();
    }

    /**
     * Valida los datos de un cliente
     * @param dto DTO del cliente a validar
     * @return mensaje de validación
     */
    public String validarDatosCliente(ClienteDTO dto) {
        if (dto == null) {
            return "❌ Los datos del cliente son obligatorios";
        }

        if (dto.getNombre() == null || dto.getNombre().trim().length() < 2) {
            return "❌ El nombre debe tener al menos 2 caracteres";
        }

        if (dto.getCorreo() == null || !dto.getCorreo().contains("@")) {
            return "❌ El correo debe tener un formato válido";
        }

        if (dto.getContraseña() == null || dto.getContraseña().length() < 6) {
            return "❌ La contraseña debe tener al menos 6 caracteres";
        }

        if (dto.getTelefono() != null && dto.getTelefono().length() < 7) {
            return "❌ El teléfono debe tener al menos 7 caracteres";
        }

        return "✅ Datos del cliente válidos";
    }

    /**
     * Obtiene información del estado del sistema
     * @return mensaje con información del estado
     */
    public String obtenerEstadoSistema() {
        return basesDeDatos.obtenerEstadoBaseDatos();
    }
}
