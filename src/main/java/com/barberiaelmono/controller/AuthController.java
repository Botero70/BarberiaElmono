package com.barberiaelmono.controller;

import com.barberiaelmono.entity.Usuario;
import com.barberiaelmono.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/registro")
    public ResponseEntity<Map<String, Object>> registrarUsuario(@RequestBody Usuario usuario) {
        Map<String, Object> response = authService.registrarUsuario(usuario);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> iniciarSesion(@RequestBody Map<String, String> loginData) {
        String username = loginData.get("username");
        String password = loginData.get("password");
        
        Map<String, Object> response = authService.iniciarSesion(username, password);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/logout")
    public ResponseEntity<Map<String, Object>> cerrarSesion(@RequestHeader("Authorization") String token) {
        // Remover "Bearer " del token si está presente
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        
        Map<String, Object> response = authService.cerrarSesion(token);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/verificar")
    public ResponseEntity<Map<String, Object>> verificarToken(@RequestHeader("Authorization") String token) {
        // Remover "Bearer " del token si está presente
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        
        Usuario usuario = authService.verificarToken(token);
        
        if (usuario != null) {
            return ResponseEntity.ok(Map.of(
                "valid", true,
                "usuario", usuario
            ));
        } else {
            return ResponseEntity.ok(Map.of(
                "valid", false,
                "message", "Token inválido"
            ));
        }
    }
}



