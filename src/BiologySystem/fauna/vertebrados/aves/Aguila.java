package BiologySystem.fauna.vertebrados.aves;

public class Aguila extends Ave {
    
    public Aguila() {
   
        super("Águila Real", "Plumas de contorno rígidas", true); 
    }
    
    // Método propio de este animal
    public void volarAlto() {
        System.out.println(this.nombre + " está volando por encima de las montañas.");
    }
}