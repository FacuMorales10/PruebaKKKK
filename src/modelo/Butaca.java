package modelo;

import java.io.Serializable;

public class Butaca implements Serializable {
    private int numero;
    private int fila;
    private EstadoButaca estado;

    public Butaca(int numero, int fila, EstadoButaca estado) {
        this.numero = numero;
        this.fila = fila;
        this.estado = estado;
    }

    // Getters y Setters cruciales
    public int getNumero() {
        return numero;
    }

    public int getFila() {
        return fila;
    }

    public EstadoButaca getEstado() {
        return estado;
    }

    public void setEstado(EstadoButaca estado) {
        this.estado = estado;
    }
}