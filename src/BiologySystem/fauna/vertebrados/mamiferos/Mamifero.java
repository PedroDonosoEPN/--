package BiologySystem.fauna.vertebrados.mamiferos;
import BiologySystem.fauna.vertebrados.Vertebrado;

public abstract class Mamifero extends Vertebrado {
    private String tipoPelo;
    private String tipoReproduccion;
    public Mamifero(String nombre) {
        super(nombre);
    }
}