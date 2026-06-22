package BiologySystem.fauna;
import BiologySystem.base.SerVivo;

public abstract class Fauna extends SerVivo {
    private  String tipoAlimentacion;
    private  String habitat;
    
    public Fauna(String nombre) {
        super(nombre);
    }
}