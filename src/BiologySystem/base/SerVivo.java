package BiologySystem.base;

public abstract class SerVivo implements ICicloVida {
    
    // El atributo es 'protected' para que las clases hijas (como Leon o Girasol) 
    // puedan acceder a él directamente si lo necesitan.
    protected String nombre;
    private String tipoAnimal;
    private   Integer edad;
    private  double peso;
    

    // Constructor que exige un nombre al crear cualquier ser vivo
    public SerVivo(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void nacer() {
        System.out.println(this.nombre + " ha nacido.");
    }

    @Override
    public void crecer() {
        System.out.println(this.nombre + " está creciendo.");
    }

    @Override
    public void reproducirse() {
        System.out.println(this.nombre + " se ha reproducido.");
    }

    @Override
    public void morir() {
        System.out.println(this.nombre + " ha muerto.");
    }
}