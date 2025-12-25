package com.barberiaelmono.service;

import com.barberiaelmono.dto.ClienteDTO;
import com.barberiaelmono.entity.Cliente;
import com.barberiaelmono.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ActualizarCliente {

    @Autowired
    private ClienteRepository clienteRepository;

    public String registrar(String nombre, String telefono, String correo, String contraseña) {
        Cliente nuevo = new Cliente();
        nuevo.setNombre(nombre);
        nuevo.setTelefono(telefono);
        nuevo.setCorreo(correo);
        nuevo.setContraseña(contraseña);
        clienteRepository.save(nuevo);
        return "✅ Cliente registrado correctamente.";
    }

    public String actualizar(String id, String nombre, String nuevoTelefono) {
        Optional<Cliente> clienteOpt = clienteRepository.findById(id);

        if (clienteOpt.isPresent()) {
            Cliente cliente = clienteOpt.get();
            cliente.setNombre(nombre);
            cliente.setTelefono(nuevoTelefono);
            clienteRepository.save(cliente);
            return "✅ Cliente actualizado correctamente.";
        } else {
            return "⚠️ No se encontró ningún Cliente con ese ID.";
        }
    }

    public List<ClienteDTO> listarTodos() {
        return clienteRepository.findAll().stream()
                .map(ClienteDTO::desdeEntidad)
                .toList();
    }

    public void eliminar(String id) {
        clienteRepository.deleteById(id);
    }
}