package modelo;

import java.io.Serializable;

public class Sala implements Serializable {
    private int numero;
    private String pelicula;
    private Butaca[][] butacas;

    public Sala(int numero, String pelicula, int filas, int asientosPorFila) {
        this.numero = numero;
        this.pelicula = pelicula;
        this.butacas = new Butaca[filas][asientosPorFila];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < asientosPorFila; j++) {
                this.butacas[i][j] = new Butaca(j + 1, i + 1, EstadoButaca.LIBRE); 
            }
        }
    }
    
    // Getters y métodos de acceso
    public Butaca[][] getButacas() {
        return butacas;
    }

    public String getPelicula() {
        return pelicula;
    }
    
    public int getNumero() {
        return numero;
    }
    
    public Butaca getButaca(int fila, int numero) {
        return this.butacas[fila - 1][numero - 1]; 
    }
    
    @Override
    public String toString() {
        return "Sala N° " + numero + " | Película: " + pelicula;
    }
}