package com.barberiaelmono.controller;

import com.barberiaelmono.service.EstadisticasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/estadisticas")
@CrossOrigin(origins = "*")
public class EstadisticasController {

    @Autowired
    private EstadisticasService estadisticasService;

    @GetMapping("/generales")
    public ResponseEntity<Map<String, Object>> obtenerEstadisticasGenerales() {
        Map<String, Object> estadisticas = estadisticasService.obtenerEstadisticasGenerales();
        return ResponseEntity.ok(estadisticas);
    }

    @GetMapping("/clientes")
    public ResponseEntity<Map<String, Object>> obtenerEstadisticasClientes() {
        Map<String, Object> estadisticas = estadisticasService.obtenerEstadisticasClientes();
        return ResponseEntity.ok(estadisticas);
    }

    @GetMapping("/sistema")
    public ResponseEntity<Map<String, Object>> obtenerResumenSistema() {
        Map<String, Object> resumen = estadisticasService.obtenerResumenSistema();
        return ResponseEntity.ok(resumen);
    }

    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Object>> obtenerDatosDashboard() {
        Map<String, Object> datos = new java.util.HashMap<>();
        
        // Combinar todas las estadísticas para el dashboard
        datos.put("generales", estadisticasService.obtenerEstadisticasGenerales());
        datos.put("clientes", estadisticasService.obtenerEstadisticasClientes());
        datos.put("sistema", estadisticasService.obtenerResumenSistema());
        
        return ResponseEntity.ok(datos);
    }
}


