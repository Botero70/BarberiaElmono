package com.barberiaelmono.interceptor;

import com.barberiaelmono.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Autowired
    private AuthService authService;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // Permitir acceso a endpoints de autenticación
        String requestURI = request.getRequestURI();
        if (requestURI.startsWith("/api/auth/")) {
            return true;
        }

        // Permitir acceso a páginas estáticas
        if (requestURI.startsWith("/") && !requestURI.startsWith("/api/")) {
            return true;
        }

        // Verificar token de autorización
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json");
            response.getWriter().write("{\"error\": \"Token de autorización requerido\"}");
            return false;
        }

        String token = authHeader.substring(7);
        if (authService.verificarToken(token) == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json");
            response.getWriter().write("{\"error\": \"Token inválido\"}");
            return false;
        }

        return true;
    }
}



