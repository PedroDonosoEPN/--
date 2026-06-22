package BiologySystem.fauna.vertebrados.reptiles;
import BiologySystem.fauna.vertebrados.Vertebrado;

public abstract class Reptil extends Vertebrado {
    private String tipoEscamas;
    public Reptil(String nombre) {
        super(nombre);
    }
}