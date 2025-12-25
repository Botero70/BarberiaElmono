package com.barberiaelmono.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "usuarios")
public class Usuario {

    @Id
    private String id;

    @Field("username")
    @Indexed(unique = true)
    private String username;

    @Field("email")
    @Indexed(unique = true)
    private String email;

    @Field("password")
    private String password;

    @Field("nombre")
    private String nombre;

    @Field("rol")
    private String rol; // ADMIN, BARBERO, CLIENTE

    @Field("activo")
    private boolean activo;

    @Field("fechaRegistro")
    private String fechaRegistro;

    @Field("telefono")
    private String telefono;

    public Usuario() {}

    public Usuario(String username, String email, String password, String nombre, String rol) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.nombre = nombre;
        this.rol = rol;
        this.activo = true;
        this.fechaRegistro = java.time.LocalDateTime.now().toString();
    }

    public Usuario(String username, String email, String password, String nombre, String rol, String telefono) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.nombre = nombre;
        this.rol = rol;
        this.telefono = telefono;
        this.activo = true;
        this.fechaRegistro = java.time.LocalDateTime.now().toString();
    }

    // Getters y setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    public String getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(String fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
}

