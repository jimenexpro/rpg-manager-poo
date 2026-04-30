package rpgmanager.model;
import java.util.ArrayList;

public class Batalla {
    public static void main(String[] args) {
        
        ArrayList<Personaje> heroes = new ArrayList<>();
        heroes.add(new Guerrero("Thorin", 3));
        heroes.add(new Mago("Gandalf", 5));
        heroes.add(new Arquero("Legolas", 4));
        
        Personaje orco = new Guerrero("Orco", 100);
        int turno = 1;
        
        while(orco.estaVivo()) {
            System.out.println("--- Turno " + turno + " ---");
            for(Personaje h : heroes) {
                if(orco.estaVivo()) {
                    h.atacar(orco);
                    System.out.println(orco);
                }
            }
            turno++;
        }
        System.out.println("Batalla terminada en " + turno + " turnos");
    }
}
