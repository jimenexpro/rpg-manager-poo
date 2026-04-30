package rpgmanager.model;

import java.util.ArrayList;
import rpgmanager.interfaces.Habilidoso;
import rpgmanager.interfaces.Sanador;

public class BatallaCompleta {
    public static void main(String[] args) {
        
        // Crear personajes
        Guerrero thorin = new Guerrero("Thorin", 3);
        Mago gandalf = new Mago("Gandalf", 5);
        Arquero legolas = new Arquero("Legolas", 4);
        Personaje orco = new Guerrero("Orco", 10);
        
        // Fase 1 — Equipar
        thorin.equiparItem("Nightblade");
        legolas.equiparItem("Bee bow");
        
        ArrayList<Personaje> heroes = new ArrayList<>();
        heroes.add(thorin);
        heroes.add(gandalf);
        heroes.add(legolas);
        
        int turno = 1;
        while(orco.estaVivo()){
            System.out.println("--- Turno " + turno + " ---");
            for(Personaje h : heroes){
                if(orco.estaVivo()){
                    if(turno == 2 && h instanceof Habilidoso){
                        ((Habilidoso) h).usarHabilidadEspecial(orco);
                    }
                    h.atacar(orco);
                    System.out.println(orco);
                }
            }
            turno++;
        }
        System.out.println("Orco a sido derrotado!!!");
        
        // Fase 3 — Sanación
        Personaje masDebil = heroes.get(0);
    for(Personaje h : heroes){
        if(h.puntosVida < masDebil.puntosVida){
            masDebil = h;
            }
    }
    for(Personaje h : heroes){
        if(h instanceof Sanador){
            ((Sanador) h).sanar(masDebil);
            }
        }   
    }
}
