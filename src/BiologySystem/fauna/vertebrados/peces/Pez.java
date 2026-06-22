package BiologySystem.fauna.vertebrados.peces;
import BiologySystem.fauna.vertebrados.Vertebrado;

public abstract class Pez extends Vertebrado {
    private String tipoAgua;
    public Pez(String nombre) {
        super(nombre);
    }
}