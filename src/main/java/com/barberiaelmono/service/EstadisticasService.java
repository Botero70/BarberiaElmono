package com.barberiaelmono.service;

import com.barberiaelmono.entity.Cliente;
import com.barberiaelmono.entity.Usuario;
import com.barberiaelmono.repository.ClienteRepository;
import com.barberiaelmono.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EstadisticasService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Map<String, Object> obtenerEstadisticasGenerales() {
        Map<String, Object> estadisticas = new HashMap<>();
        
        // Estadísticas de clientes
        long totalClientes = clienteRepository.count();
        estadisticas.put("totalClientes", totalClientes);
        
        // Estadísticas de usuarios
        long totalUsuarios = usuarioRepository.count();
        long usuariosActivos = usuarioRepository.countByActivoTrue();
        estadisticas.put("totalUsuarios", totalUsuarios);
        estadisticas.put("usuariosActivos", usuariosActivos);
        
        // Estadísticas por rol
        Map<String, Long> usuariosPorRol = new HashMap<>();
        usuariosPorRol.put("ADMIN", usuarioRepository.countByRol("ADMIN"));
        usuariosPorRol.put("BARBERO", usuarioRepository.countByRol("BARBERO"));
        usuariosPorRol.put("CLIENTE", usuarioRepository.countByRol("CLIENTE"));
        estadisticas.put("usuariosPorRol", usuariosPorRol);
        
        // Fecha de generación
        estadisticas.put("fechaGeneracion", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        
        return estadisticas;
    }

    public Map<String, Object> obtenerEstadisticasClientes() {
        Map<String, Object> estadisticas = new HashMap<>();
        
        List<Cliente> clientes = clienteRepository.findAll();
        long totalClientes = clientes.size();
        
        // Clientes con teléfono
        long clientesConTelefono = clientes.stream()
                .filter(cliente -> cliente.getTelefono() != null && !cliente.getTelefono().trim().isEmpty())
                .count();
        
        // Clientes con correo válido
        long clientesConCorreoValido = clientes.stream()
                .filter(cliente -> cliente.getCorreo() != null && cliente.getCorreo().contains("@"))
                .count();
        
        estadisticas.put("totalClientes", totalClientes);
        estadisticas.put("clientesConTelefono", clientesConTelefono);
        estadisticas.put("clientesConCorreoValido", clientesConCorreoValido);
        estadisticas.put("porcentajeCompletitud", totalClientes > 0 ? 
            Math.round(((double)(clientesConTelefono + clientesConCorreoValido) / (totalClientes * 2)) * 100) : 0);
        
        return estadisticas;
    }

    public Map<String, Object> obtenerResumenSistema() {
        Map<String, Object> resumen = new HashMap<>();
        
        // Estado de la base de datos
        boolean bdConectada = true;
        try {
            clienteRepository.count();
        } catch (Exception e) {
            bdConectada = false;
        }
        
        resumen.put("baseDatosConectada", bdConectada);
        resumen.put("timestamp", System.currentTimeMillis());
        resumen.put("version", "1.0.0");
        resumen.put("estado", bdConectada ? "Operativo" : "Con problemas");
        
        return resumen;
    }
}


