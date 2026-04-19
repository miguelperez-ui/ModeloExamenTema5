package domotica;

/**
 * Excepción para errores de dispositivo apagado
 */
public class DispositivoApagadoException extends Exception {
    public DispositivoApagadoException() {
        super("Error: el dispositivo está apagado.");  
    }
}