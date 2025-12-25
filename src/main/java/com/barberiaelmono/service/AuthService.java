package com.barberiaelmono.service;

import com.barberiaelmono.entity.Usuario;
import com.barberiaelmono.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private PasswordService passwordService;

    // Registrar nuevo usuario
    public Map<String, Object> registrarUsuario(Usuario usuario) {
        Map<String, Object> response = new HashMap<>();
        
        // Validar contraseña
        if (!passwordService.isStrongPassword(usuario.getPassword())) {
            response.put("success", false);
            response.put("message", "La contraseña debe tener al menos 8 caracteres, incluir mayúsculas, minúsculas, números y caracteres especiales");
            return response;
        }
        
        // Verificar si el username ya existe
        if (usuarioRepository.existsByUsername(usuario.getUsername())) {
            response.put("success", false);
            response.put("message", "El nombre de usuario ya existe");
            return response;
        }
        
        // Verificar si el email ya existe
        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            response.put("success", false);
            response.put("message", "El email ya está registrado");
            return response;
        }
        
        // Encriptar contraseña
        usuario.setPassword(passwordService.encodePassword(usuario.getPassword()));

        // Asegurar estado activo y fecha de registro
        usuario.setActivo(true);
        usuario.setFechaRegistro(java.time.LocalDateTime.now().toString());
        
        // Guardar usuario
        Usuario usuarioGuardado = usuarioRepository.save(usuario);
        
        // No devolver la contraseña encriptada
        usuarioGuardado.setPassword(null);
        
        response.put("success", true);
        response.put("message", "Usuario registrado correctamente");
        response.put("usuario", usuarioGuardado);
        
        return response;
    }

    // Iniciar sesión
    public Map<String, Object> iniciarSesion(String username, String password) {
        Map<String, Object> response = new HashMap<>();

        // Buscar por username
        java.util.List<Usuario> usuarios = usuarioRepository.findByUsername(username);

        if (usuarios == null || usuarios.isEmpty()) {
            response.put("success", false);
            response.put("message", "Usuario no encontrado");
            return response;
        }

        if (usuarios.size() > 1) {
            response.put("success", false);
            response.put("message", "Se encontraron usuarios duplicados para ese username. Contacta al administrador.");
            return response;
        }

        Usuario usuario = usuarios.get(0);

        // Validar estado activo (si el documento no tiene el campo 'activo', por defecto lo tratamos como inactivo)
        if (!usuario.isActivo()) {
            response.put("success", false);
            response.put("message", "Usuario inactivo. Contacta al administrador.");
            return response;
        }

        // Validar contraseña
        if (!passwordService.matches(password, usuario.getPassword())) {
            response.put("success", false);
            response.put("message", "Contraseña incorrecta");
            return response;
        }

        // Generar token JWT
        String token = jwtService.generateToken(usuario.getUsername(), usuario.getRol());

        // No devolver la contraseña encriptada
        usuario.setPassword(null);

        response.put("success", true);
        response.put("message", "Sesión iniciada correctamente");
        response.put("token", token);
        response.put("usuario", usuario);

        return response;
    }

    // Cerrar sesión
    public Map<String, Object> cerrarSesion(String token) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            // Con JWT no necesitamos almacenar sesiones en el servidor
            // El token se invalida automáticamente al expirar
            response.put("success", true);
            response.put("message", "Sesión cerrada correctamente");
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error al cerrar sesión");
        }
        
        return response;
    }

    // Verificar si el token es válido
    public Usuario verificarToken(String token) {
        try {
            String username = jwtService.extractUsername(token);
            java.util.List<Usuario> usuarios = usuarioRepository.findByUsernameAndActivoTrue(username);

            if (usuarios != null && usuarios.size() == 1 && jwtService.validateToken(token, username)) {
                Usuario usuario = usuarios.get(0);
                usuario.setPassword(null); // No devolver la contraseña
                return usuario;
            }
        } catch (Exception e) {
            // Token inválido o expirado
        }
        return null;
    }

    // Obtener usuario por token
    public Usuario getUsuarioPorToken(String token) {
        return verificarToken(token);
    }
}

