package com.barberiaelmono;

import com.barberiaelmono.dto.ClienteDTO;
import com.barberiaelmono.service.ActualizarCliente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController  {

    private final ActualizarCliente actualizarCliente;

    @Autowired
    public ClienteController(ActualizarCliente actualizarCliente) {
        this.actualizarCliente = actualizarCliente;
    }

    @PostMapping
    public ResponseEntity<String> registrarCliente(@RequestBody ClienteDTO dto) {
        String respuesta = actualizarCliente.registrar(dto.getNombre(), dto.getTelefono());
        return ResponseEntity.ok(respuesta);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> actualizarCliente(@PathVariable Integer id, @RequestBody ClienteDTO dto) {
        String respuesta = actualizarCliente.actualizar(id, dto.getNombre(), dto.getTelefono());
        return ResponseEntity.ok(respuesta);
    }
    
    @GetMapping("/ping")
    public ResponseEntity<String> ping(){
        return ResponseEntity.ok("Controlador activo");
    }

    @GetMapping
    public ResponseEntity<List<ClienteDTO>> listarClientes() {
        List<ClienteDTO> clientes = actualizarCliente.listarTodos();
        return ResponseEntity.ok(clientes);
    }
} 