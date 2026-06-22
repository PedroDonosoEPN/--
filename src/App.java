
// Importamos las clases específicas que vamos a usar
import BiologySystem.fauna.vertebrados.aves.Aguila;
import BiologySystem.fauna.vertebrados.mamiferos.Unicornio;
import BiologySystem.flora.silvestre.Girasol;

public class App {
    public static void main(String[] args) {
        
        System.out.println("=== SISTEMA BIOLÓGICO INICIADO ===\n");

        // 1. Probando el animal fantástico (Unicornio)
        // Usamos los atributos que definimos: color de cuerno y nivel de magia
        Unicornio pegaso = new Unicornio(); 
        
        System.out.println("--- CICLO DEL UNICORNIO ---");
        pegaso.nacer();         // Heredado de SerVivo
        pegaso.crecer();        // Heredado de SerVivo
        pegaso.usarMagia();     // Método propio del Unicornio
        pegaso.reproducirse();  // Heredado de SerVivo
        pegaso.morir();         // Heredado de SerVivo


        // 2. Probando el Ave (Águila)
        // Usamos los atributos de Ave: nombre, tipo de plumaje, y si tiene alas (true)
        Aguila aguilaReal = new Aguila(); 
        
        System.out.println("\n--- CICLO DEL ÁGUILA ---");
        aguilaReal.nacer();
        aguilaReal.volarAlto(); // Método propio del Águila
        aguilaReal.volar();     // Método heredado de Ave (comprueba las alas)
        aguilaReal.morir();


        // 3. Probando la Flora (Girasol)
        Girasol girasol = new Girasol();
        
        System.out.println("\n--- CICLO DEL GIRASOL ---");
        girasol.nacer();
        girasol.realizarFotosintesis(); // Método heredado de Flora
        girasol.crecer();
    }
}