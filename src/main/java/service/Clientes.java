package service;

import jakarta.persistence.Id;

@Entity // Indica que esta clase es una entidad JPA
@Table(name = "clientes") // Nombre de la tabla en tu base de datos
public class Clientes {

    @Id // Clave primaria (puede ser teléfono o un id numérico)
    private String telefono;

    private String nombre;

    // Constructor vacío obligatorio para JPA
    public Clientes() {
    }

    public Clientes(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public static Object get(String telefono) {
        return null;
    }

    // Getters y Setters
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
}
