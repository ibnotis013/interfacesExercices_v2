package edu.ledo.excercice2;

import edu.ledo.excercice2.entidadesjuego.CofreMadera;
import edu.ledo.excercice2.entidadesjuego.Fantasma;
import edu.ledo.excercice2.entidadesjuego.Guerrero;

public class Principal {
    static void main() {


        Guerrero guerrero1 = new Guerrero("Ruben", 10, 5);
        Fantasma fantasma1 = new Fantasma("Iker", 100, 12321);
        CofreMadera cofre1 = new CofreMadera("Nico", 300, 5);

        SistemaDeCombate.resolverGolpe(fantasma1, guerrero1);

    }
}
