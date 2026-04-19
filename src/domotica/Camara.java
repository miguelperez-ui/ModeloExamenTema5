package domotica;

/**
 * Clase que representa una cámara de seguridad con alertas y grabación.
 */
public class Camara extends Dispositivos implements Alertas {

    private String resolucion; 
    private boolean grabando; 
    private boolean alertaActiva; 
    private String mensajeAlerta; 

    public Camara(String nombre, String marca, double precio, String resolucion) {
        super(nombre, marca, precio); 
        this.resolucion = resolucion; 
        this.grabando = false; 
    }

    // --- Métodos de Grabación --- 
    public void iniciarGrabacion() throws DispositivoApagadoException {
        if (!this.estaEncendido) throw new DispositivoApagadoException(); 
        this.grabando = true;
    }

    public void detenerGrabacion() {
        this.grabando = false;
    }

    // --- Interfaz Alertas --- 
    @Override
    public void activar(String mensaje) throws DispositivoApagadoException {
        if (!this.estaEncendido) throw new DispositivoApagadoException(); 
        this.alertaActiva = true;
        this.mensajeAlerta = mensaje;
    }

    @Override
    public void desactivar() throws DispositivoApagadoException {
        if (!this.estaEncendido) throw new DispositivoApagadoException(); 
        this.alertaActiva = false;
    }

    @Override
    public boolean informar() {
        return this.alertaActiva;
    }

    @Override
    public String toString() {
        return "Cámara: " + nombre + " [" + resolucion + "] Grabando: " + grabando + " | Alerta: " + alertaActiva;
    }

	
		
	}
