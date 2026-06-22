package BiologySystem.fauna.vertebrados.aves;

import BiologySystem.fauna.vertebrados.Vertebrado;

public abstract class Ave extends Vertebrado {
    
    private String tipoPlumaje;
    private boolean alas; // Mejor usar el tipo primitivo boolean

    // El constructor ahora recibe los parámetros necesarios para inicializar los atributos
    public Ave(String nombre, String tipoPlumaje, boolean alas) {
        super(nombre);
        this.tipoPlumaje = tipoPlumaje;
        this.alas = alas;
    }

    public void volar() {
        if (this.alas) {
            // Se quitan los paréntesis () de nombre
            System.out.println(this.nombre + " está volando.");
        } else {
            System.out.println(this.nombre + " no puede volar.");
        }
    }
}