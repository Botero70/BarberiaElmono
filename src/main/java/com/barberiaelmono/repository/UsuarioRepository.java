package com.barberiaelmono.repository;

import com.barberiaelmono.entity.Usuario;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends MongoRepository<Usuario, String> {
    
    // Buscar por username
    java.util.List<Usuario> findByUsername(String username);
    
    // Buscar por email
    Usuario findByEmail(String email);
    
    // Verificar si existe un usuario por username
    boolean existsByUsername(String username);
    
    // Verificar si existe un usuario por email
    boolean existsByEmail(String email);
    
    // Buscar por username y activo
    java.util.List<Usuario> findByUsernameAndActivoTrue(String username);
    
    // Contar usuarios activos
    long countByActivoTrue();
    
    // Contar usuarios por rol
    long countByRol(String rol);
}

