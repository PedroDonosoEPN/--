package BiologySystem.flora;
import BiologySystem.base.SerVivo;

public abstract class Flora extends SerVivo {

    private String nombreComun;
    private String nombreCientifico;
    private  String tipoFotosintesis;

    public Flora(String nombre) {
        super(nombre);
    }
    
    // Podemos agregar un comportamiento general para las plantas
    public void realizarFotosintesis() {
        System.out.println(this.nombre + " está realizando la fotosíntesis.");
    }
}