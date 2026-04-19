package domotica;

public class Altavoz extends Dispositivos implements Graduable {
    private String asistente;
    private int volumen;

    public Altavoz(String nombre, String marca, double precio, String asistente) {
        super(nombre, marca, precio);
        this.asistente = asistente;
        this.volumen = 30; // Por defecto 30 
    }

    @Override
    public void subir() throws DispositivoApagadoException {
        if (!estaEncendido) throw new DispositivoApagadoException(); 
        this.volumen = Math.min(100, this.volumen + 5); // Máximo 100 e incrementa 5 
    }

    @Override
    public void bajar() throws DispositivoApagadoException {
        if (!estaEncendido) throw new DispositivoApagadoException(); 
        this.volumen = Math.max(0, this.volumen - 5); 
    }

    @Override
    public String toString() {
        return "Altavoz [" + nombre + ", " + marca + "] Asistente: " + asistente + ", Vol: " + volumen + ", Precio: " + precio + "€"; // [cite: 28]
    }
    
    public String getAsistente() { return asistente; } // Necesario para el programa principal 
}