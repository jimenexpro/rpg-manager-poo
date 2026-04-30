package rpgmanager;

import rpgmanager.model.Guerrero;
import rpgmanager.model.Mago;
import rpgmanager.model.Arquero;

public class RPGManager {
    public static void main(String[] args) {
    
        Guerrero thorin = new Guerrero("Thorin", 3);
        Mago gandalf = new Mago("Gandalf", 5);
        Arquero legolas = new Arquero("Legolas", 4);

        System.out.println(thorin);
        System.out.println(gandalf);
        System.out.println(legolas);
    }
    
}
