package com.barberiaelmono.repository;

import com.barberiaelmono.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Integer> {

    // Método personalizado para buscar por nombre
    Optional<Cliente> findByNombre(String nombre);
} 