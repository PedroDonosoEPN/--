package BiologySystem.fauna.invertebrados;
import BiologySystem.fauna.Fauna;

public abstract class Invertebrado extends Fauna {
    private String tipoInvertebrado;
    private Integer numeroPatas;
  
    public Invertebrado(String nombre) {
        super(nombre);
    }
}