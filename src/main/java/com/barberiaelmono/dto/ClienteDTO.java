package com.barberiaelmono.dto;

import jakarta.validation.constraints.NotNull;
import com.barberiaelmono.entity.Cliente;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ClienteDTO {

    private Integer id;

    @NotNull
    @JsonProperty("nombre")
    private String nombre;

    @NotNull
    @JsonProperty("telefono")
    private String telefono;

    // Constructor vacío requerido por Spring
    public ClienteDTO() {}

    // Constructor completo
    public ClienteDTO(Integer id, String nombre, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
    }

    // Constructor sin ID (para registrar)
    public ClienteDTO(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
    }

    // Conversión desde entidad
    public static ClienteDTO desdeEntidad(Cliente Cliente) {
        return new ClienteDTO(
                Cliente.getId(),
                Cliente.getNombre(),
                Cliente.getTelefono());
    }

    // Getters y setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return "ClienteDTO{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", telefono='" + telefono + '\'' +
                '}';
    }
} 