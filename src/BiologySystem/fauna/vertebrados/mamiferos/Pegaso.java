package BiologySystem.fauna.vertebrados.mamiferos;

public class Pegaso extends Caballo {
    private String tipoAlas;
    public Pegaso() {
        // Usa el constructor protegido de Caballo
        super("Pegaso Alado");
    }

    public void volar() {
        System.out.println(this.nombre + " despliega sus alas y comienza a volar.");
    }
}