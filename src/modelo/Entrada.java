package modelo;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Entrada implements Serializable {
    private Cliente cliente;
    private Sala sala;
    private Butaca butaca;
    private LocalDateTime fechaCompra; // Opcional pero recomendado para el registro

    public Entrada(Cliente cliente, Sala sala, Butaca butaca) {
        this.cliente = cliente;
        this.sala = sala;
        this.butaca = butaca;
        this.fechaCompra = LocalDateTime.now();
    }
    
    // Getters
    public Cliente getCliente() {
        return cliente;
    }

    public Sala getSala() {
        return sala;
    }

    public Butaca getButaca() {
        return butaca;
    }

    public LocalDateTime getFechaCompra() {
        return fechaCompra;
    }
}