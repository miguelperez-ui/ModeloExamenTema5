package principal;

import domotica.*; 
import java.util.*;

public class Main {
    public static void main(String[] args) {
        // a) Tabla capaz de contener cualquier dispositivo [cite: 44]
        List<Dispositivos> catalogo = new ArrayList<>();
        
        catalogo.add(new Altavoz("Echo Dot", "Amazon", 59.99, "Alexa"));
        catalogo.add(new Luces("Hue", "Philips", 29.50, "Blanco"));
        catalogo.add(new Termostato("Nest", "Google", 199.00, 21.5));
        catalogo.add(new Camara("Arlo Pro", "Arlo", 150.00, "4K"));

        // b) Ordenar por precio e imprimir [cite: 45]
        Collections.sort(catalogo);
        System.out.println("--- Catálogo Ordenado por Precio ---");
        for (Dispositivos d : catalogo) System.out.println(d);

        // c) Recorrer, encender y ejecutar acciones protegidas [cite: 46, 47]
        System.out.println("\n--- Ejecutando acciones ---");
        for (Dispositivos d : catalogo) {
            d.encender(); 
            try {
                if (d instanceof Altavoz) {
                    ((Altavoz) d).subir(); 
                    ((Altavoz) d).subir();
                } else if (d instanceof Luces) {
                    ((Luces) d).subir(); 
                } else if (d instanceof Termostato) {
                    ((Termostato) d).activar("¡Frío extremo!"); 
                } else if (d instanceof Camara) {
                    ((Camara) d).iniciarGrabacion(); 
                }
            } catch (DispositivoApagadoException e) {
                System.out.println(e.getMessage());
            }
            System.out.println(d);
        }

        // d) Probar error de dispositivo apagado [cite: 53]
        System.out.println("\n--- Prueba de error forzado ---");
        Altavoz prueba = new Altavoz("HomePod", "Apple", 300, "Siri");
        prueba.apagar(); // Nos aseguramos que está apagado [cite: 53]
        try {
            prueba.subir(); 
        } catch (DispositivoApagadoException e) {
            System.out.println("Capturado: " + e.getMessage()); 
        }
    }
}