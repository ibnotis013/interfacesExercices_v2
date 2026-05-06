package edu.ledo.excercice2;

import edu.ledo.excercice2.entidadesjuego.EntidadJuego;
import edu.ledo.excercice2.interfaces.Atacante;
import edu.ledo.excercice2.interfaces.Daniable;

public class SistemaDeCombate {


    public static void resolverGolpe(Atacante a, Daniable b){
    /*TODO: Dentro del método, el atacante imprime
    un mensaje de ataque, y el objeto Daniable ejecuta su método recibirDano().*/

        System.out.println("Se produce el ataque");
        a.atacar((EntidadJuego)b);
    }


}
