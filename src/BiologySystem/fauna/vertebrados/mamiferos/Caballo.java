package BiologySystem.fauna.vertebrados.mamiferos;

public class Caballo extends Mamifero {
    public Caballo() {
        super("Caballo Normal");
    }
    
    // Este constructor permite que las clases hijas cambien el nombre
    protected Caballo(String nombreEspecie) {
        super(nombreEspecie);
    }
}