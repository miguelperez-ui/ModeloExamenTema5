package domotica;

/**
 * Clase que representa una luz inteligente.
 */
public class Luces extends Dispositivos implements Graduable {
    
    private String color;
    private int brillo;

    /**
     * Constructor para las luces inteligentes.
     * @param nombre Nombre comercial del dispositivo.
     * @param marca Marca del fabricante.
     * @param precio Precio de venta.
     * @param color Color inicial de la luz.
     */
    public Luces(String nombre, String marca, double precio, String color) {
        super(nombre, marca, precio);
        this.color = color;
        this.brillo = 50; // El brillo parte por defecto en 50 
    }

    @Override
    public void subir() throws DispositivoApagadoException {
        // Solo puede realizarse si está encendido 
        if (!this.estaEncendido) {
            throw new DispositivoApagadoException(); 
        }
        // Aumenta en 10 unidades sin superar 100 
        this.brillo = Math.min(100, this.brillo + 10);
    }

    @Override
    public void bajar() throws DispositivoApagadoException {
        // Solo puede realizarse si está encendido 
        if (!this.estaEncendido) {
            throw new DispositivoApagadoException(); 
        }
        // Reduce en 10 unidades sin bajar de 0 
        this.brillo = Math.max(0, this.brillo - 10);
    }

    
    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
        
        String estado = estaEncendido ? "Encendido" : "Apagado";
        return "Luz: " + nombre + " (" + marca + ") | Color: " + color + 
               " | Brillo: " + brillo + " | Estado: " + estado + 
               " | Precio: " + precio + "€";
    }
}