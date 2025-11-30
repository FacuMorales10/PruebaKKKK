package modelo;

import java.io.Serializable;

public class Cliente implements Serializable {
    private String nombre;
    private String email;
    private String contrasena; // Idealmente hasheada, pero String para simplicidad

    public Cliente(String nombre, String email, String contrasena) {
        this.nombre = nombre;
        this.email = email;
        this.contrasena = contrasena;
    }

    // Métodos de encapsulación y negocio
    public String getEmail() {
        return email;
    }
    
    public String getNombre() {
        return nombre;
    }

    public boolean verificarContrasena(String intentoContrasena) {
        return this.contrasena.equals(intentoContrasena);
    }
}