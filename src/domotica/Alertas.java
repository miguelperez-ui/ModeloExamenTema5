package domotica;

public interface Alertas {
   
    public void activar(String mensaje) throws DispositivoApagadoException;
    public void desactivar() throws DispositivoApagadoException;
    public boolean informar();
}