package BiologySystem.fauna.vertebrados.mamiferos;

public class Unicornio extends Caballo {
    public Unicornio() {
        // Usa el constructor protegido de Caballo
        super("Unicornio Místico"); 
    }

    public void usarMagia() {
        System.out.println(this.nombre + " brilla y usa magia con su cuerno.");
    }
}