package com.barberiaelmono;

import com.barberiaelmono.dto.ClienteDTO;
import com.barberiaelmono.service.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173", "http://127.0.0.1:3000", "http://127.0.0.1:5173"})
@RestController
@RequestMapping("/api/clientes")
public class ClienteController  {

    private final Clientes clientes;

    @Autowired
    public ClienteController(Clientes clientes) {
        this.clientes = clientes;
    }

    // ========== ENDPOINTS PRINCIPALES ==========
    
    @PostMapping
    public ResponseEntity<String> registrarCliente(@Valid @RequestBody ClienteDTO dto) {
        String respuesta = clientes.registrarCliente(dto);
        return ResponseEntity.ok(respuesta);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> actualizarCliente(@PathVariable String id, @Valid @RequestBody ClienteDTO dto) {
        String respuesta = clientes.actualizarCliente(id, dto);
        return ResponseEntity.ok(respuesta);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarCliente(@PathVariable String id) {
        String respuesta = clientes.eliminarCliente(id);
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping
    public ResponseEntity<List<ClienteDTO>> listarClientes() {
        List<ClienteDTO> clientesList = clientes.obtenerTodosLosClientes();
        return ResponseEntity.ok(clientesList);
    }

    // ========== ENDPOINTS DE BÚSQUEDA ==========
    
    @GetMapping("/{id}")
    public ResponseEntity<ClienteDTO> obtenerClientePorId(@PathVariable String id) {
        ClienteDTO cliente = clientes.obtenerClientePorId(id);
        if (cliente != null) {
            return ResponseEntity.ok(cliente);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/buscar/nombre/{nombre}")
    public ResponseEntity<List<ClienteDTO>> buscarClientesPorNombre(@PathVariable String nombre) {
        List<ClienteDTO> clientesList = clientes.buscarClientesPorNombre(nombre);
        return ResponseEntity.ok(clientesList);
    }

    @GetMapping("/buscar/correo/{correo}")
    public ResponseEntity<ClienteDTO> obtenerClientePorCorreo(@PathVariable String correo) {
        ClienteDTO cliente = clientes.obtenerClientePorCorreo(correo);
        if (cliente != null) {
            return ResponseEntity.ok(cliente);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // ========== ENDPOINTS DE INFORMACIÓN ==========
    
    @GetMapping("/ping")
    public ResponseEntity<String> ping(){
        return ResponseEntity.ok("Controlador activo - Servicios de BD disponibles");
    }

    @GetMapping("/estadisticas")
    public ResponseEntity<String> obtenerEstadisticas() {
        String estadisticas = clientes.obtenerEstadisticas();
        return ResponseEntity.ok(estadisticas);
    }

    @GetMapping("/estado")
    public ResponseEntity<String> obtenerEstadoSistema() {
        String estado = clientes.obtenerEstadoSistema();
        return ResponseEntity.ok(estado);
    }

    @GetMapping("/contar")
    public ResponseEntity<Long> contarClientes() {
        long total = clientes.contarClientes();
        return ResponseEntity.ok(total);
    }

    // ========== ENDPOINTS DE VALIDACIÓN ==========
    
    @PostMapping("/validar")
    public ResponseEntity<String> validarDatosCliente(@RequestBody ClienteDTO dto) {
        String validacion = clientes.validarDatosCliente(dto);
        return ResponseEntity.ok(validacion);
    }

    @GetMapping("/existe/{id}")
    public ResponseEntity<Boolean> existeCliente(@PathVariable String id) {
        boolean existe = clientes.existeCliente(id);
        return ResponseEntity.ok(existe);
    }
} 