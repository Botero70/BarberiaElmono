package service;

public class TestClientes{
    public static void main(String[] args) {
        Clientes cliente = new Clientes("Juan Camilo", "3009876543");

        System.out.println("Nombre: " + cliente.getNombre());
        System.out.println("Teléfono: " + cliente.getTelefono());
    }
}