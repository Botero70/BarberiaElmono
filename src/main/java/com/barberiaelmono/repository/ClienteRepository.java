package com.barberiaelmono.repository;

import com.barberiaelmono.entity.Cliente;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClienteRepository extends MongoRepository<Cliente, String> {

    // Método personalizado para buscar por nombre
    Optional<Cliente> findByNombre(String nombre);
} 