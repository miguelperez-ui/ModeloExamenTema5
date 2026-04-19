package domotica;

/**
 * Clase que representa un termostato inteligente con sistema de alertas.
 */
public class Termostato extends Dispositivos implements Alertas {

    private double tempObjetivo;
    private String modo; // Ejemplo: "Inverno", "Verano"
    private boolean alertaActiva;
    private String mensajeAlerta;

    public Termostato(String nombre, String marca, double precio, double tempObjetivo) {
        super(nombre, marca, precio);
        this.tempObjetivo = tempObjetivo;
        this.modo = "Estandar"; // Modo inicial
        this.alertaActiva = false;
        this.mensajeAlerta = "";
    }

    // Método específico del termostato para alternar modos 
    public void cambiarModo() {
        if (this.modo.equals("Estandar")) {
            this.modo = "Ahorro";
        } else {
            this.modo = "Estandar";
        }
    }

    // --- Implementación de la interfaz Alertas ---

    @Override
    public void activar(String mensaje) throws DispositivoApagadoException {
        // Solo si está encendido 
        if (!this.estaEncendido) {
            throw new DispositivoApagadoException();
        }
        this.alertaActiva = true;
        this.mensajeAlerta = mensaje;
    }

    @Override
    public void desactivar() throws DispositivoApagadoException {
        // Solo si está encendido 
        if (!this.estaEncendido) {
            throw new DispositivoApagadoException();
        }
        this.alertaActiva = false;
        this.mensajeAlerta = "";
    }

    @Override
    public boolean informar() {
        // Informa si hay una alerta activa 
        return this.alertaActiva;
    }

    @Override
    public String toString() {
        String estadoAlerta = alertaActiva ? "ACTIVA (" + mensajeAlerta + ")" : "Ninguna";
        return "Termostato: " + nombre + " | Modo: " + modo + 
               " | Temp: " + tempObjetivo + "ºC | Alerta: " + estadoAlerta;
    }


		
	}
