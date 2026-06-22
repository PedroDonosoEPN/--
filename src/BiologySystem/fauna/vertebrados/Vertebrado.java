package BiologySystem.fauna.vertebrados;
import BiologySystem.fauna.Fauna;

public abstract class Vertebrado extends Fauna {
    private String tipoSangre;
     
    public Vertebrado(String nombre) {
        super(nombre);
    }
}