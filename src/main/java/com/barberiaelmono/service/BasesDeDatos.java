package com.barberiaelmono.service;

import com.barberiaelmono.entity.Cliente;
import com.barberiaelmono.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Clase para operaciones generales de base de datos
 * Maneja conexiones y operaciones básicas con MongoDB
 */
@Service
public class BasesDeDatos {

    @Autowired
    private ClienteRepository clienteRepository;

    /**
     * Verifica si la conexión a la base de datos está activa
     * @return true si la conexión está activa, false en caso contrario
     */
    public boolean verificarConexion() {
        try {
            clienteRepository.count();
            return true;
        } catch (Exception e) {
            System.err.println("Error al conectar con la base de datos: " + e.getMessage());
            return false;
        }
    }

    /**
     * Obtiene el total de clientes en la base de datos
     * @return número total de clientes
     */
    public long contarClientes() {
        try {
            return clienteRepository.count();
        } catch (Exception e) {
            System.err.println("Error al contar clientes: " + e.getMessage());
            return 0;
        }
    }

    /**
     * Busca un cliente por su ID
     * @param id ID del cliente a buscar
     * @return Optional con el cliente si existe
     */
    public Optional<Cliente> buscarPorId(String id) {
        try {
            return clienteRepository.findById(id);
        } catch (Exception e) {
            System.err.println("Error al buscar cliente por ID: " + e.getMessage());
            return Optional.empty();
        }
    }

    /**
     * Busca un cliente por su nombre
     * @param nombre nombre del cliente a buscar
     * @return Optional con el cliente si existe
     */
    public Optional<Cliente> buscarPorNombre(String nombre) {
        try {
            return clienteRepository.findByNombre(nombre);
        } catch (Exception e) {
            System.err.println("Error al buscar cliente por nombre: " + e.getMessage());
            return Optional.empty();
        }
    }

    /**
     * Obtiene todos los clientes de la base de datos
     * @return lista de todos los clientes
     */
    public List<Cliente> obtenerTodosLosClientes() {
        try {
            return clienteRepository.findAll();
        } catch (Exception e) {
            System.err.println("Error al obtener todos los clientes: " + e.getMessage());
            return List.of();
        }
    }

    /**
     * Verifica si existe un cliente con el correo especificado
     * @param correo correo a verificar
     * @return true si existe, false en caso contrario
     */
    public boolean existeClienteConCorreo(String correo) {
        try {
            return clienteRepository.findAll().stream()
                    .anyMatch(cliente -> cliente.getCorreo().equals(correo));
        } catch (Exception e) {
            System.err.println("Error al verificar correo: " + e.getMessage());
            return false;
        }
    }

    /**
     * Obtiene información del estado de la base de datos
     * @return mensaje con información del estado
     */
    public String obtenerEstadoBaseDatos() {
        if (verificarConexion()) {
            long totalClientes = contarClientes();
            return String.format("✅ Base de datos conectada. Total de clientes: %d", totalClientes);
        } else {
            return "❌ Error de conexión con la base de datos";
        }
    }
}

