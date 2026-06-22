package BiologySystem.fauna.vertebrados.anfibios;

public class Rana extends Anfibio {
    public Rana() {
        super("Rana de Cristal");
    }
    
    // Método propio opcional
    public void saltar() {
        System.out.println(this.nombre + " está dando un gran salto.");
    }
}