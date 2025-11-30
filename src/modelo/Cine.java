package modelo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Cine implements Serializable {
    
    private Map<String, Cliente> clientes; 
    private List<Sala> salas; 
    private List<Entrada> entradas; 

    public Cine() {
        this.clientes = new HashMap<>();
        this.salas = new ArrayList<>();
        this.entradas = new ArrayList<>();
        
        // Inicialización de salas para pruebas
        this.salas.add(new Sala(1, "Duna: Parte Dos", 10, 15));
        this.salas.add(new Sala(2, "Oppenheimer", 8, 12)); 
    }
    
    // Lógica de Negocio O(1)
    public boolean registrarCliente(Cliente nuevoCliente) {
        if (this.clientes.containsKey(nuevoCliente.getEmail())) {
            return false; 
        }
        this.clientes.put(nuevoCliente.getEmail(), nuevoCliente);
        return true; 
    }

    public Cliente iniciarSesion(String email, String password) {
        if (!this.clientes.containsKey(email)) {
            return null; 
        }
        Cliente cliente = this.clientes.get(email);
        
        if (cliente.verificarContrasena(password)) {
            return cliente; 
        } else {
            return null; 
        }
    }

    // Lógica de Compra (Transacción)
    public int comprarEntradas(Cliente cliente, Sala sala, List<Butaca> butacasACrear) {
        int contador = 0;
        for (Butaca butaca : butacasACrear) {
            butaca.setEstado(EstadoButaca.OCUPADA); 
            Entrada nuevaEntrada = new Entrada(cliente, sala, butaca);
            this.entradas.add(nuevaEntrada); 
            contador++;
        }
        return contador;
    }

    // Getters
    public List<Sala> getSalas() {
        return salas;
    }

    public List<Entrada> getEntradas() {
        return entradas;
    }
}