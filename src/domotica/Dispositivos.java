package domotica;

public abstract class Dispositivos implements Comparable<Dispositivos> {
    protected String nombre;
    protected String marca;
    protected double precio;
    protected boolean estaEncendido; 

    public Dispositivos(String nombre, String marca, double precio) {
        this.nombre = nombre;
        this.marca = marca;
        this.precio = precio;
        this.estaEncendido = false; 
    }

    public void encender() { this.estaEncendido = true; }
    public void apagar() { this.estaEncendido = false; } 

    @Override
    public int compareTo(Dispositivos otro) {
        return Double.compare(this.precio, otro.precio); 
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Dispositivos other = (Dispositivos) obj;
        return nombre.equalsIgnoreCase(other.nombre) && marca.equalsIgnoreCase(other.marca); 
    }

    @Override
    public abstract String toString(); 
}