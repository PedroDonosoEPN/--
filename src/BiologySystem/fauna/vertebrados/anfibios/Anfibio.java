package BiologySystem.fauna.vertebrados.anfibios;
import BiologySystem.fauna.vertebrados.Vertebrado;

public abstract class Anfibio extends Vertebrado {
    private String nivelToxicidad;
    public Anfibio(String nombre) {
        super(nombre);
    }
}