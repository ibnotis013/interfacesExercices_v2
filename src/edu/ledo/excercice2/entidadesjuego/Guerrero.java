package edu.ledo.excercice2.entidadesjuego;

import edu.ledo.excercice2.interfaces.Atacante;
import edu.ledo.excercice2.interfaces.Daniable;
import edu.ledo.excercice2.interfaces.Hablador;
import edu.ledo.excercice2.interfaces.Movible;

public class Guerrero extends EntidadJuego implements Hablador, Atacante, Daniable, Movible {
    private int fuerza;

    public Guerrero(String nombre, int vida, int fuerza) {
        super(nombre, vida);
        this.fuerza = fuerza;
    }

    public int getFuerza() {
        return fuerza;
    }

    public void setFuerza(int fuerza) {
        this.fuerza = fuerza;
    }

    @Override
    public String toString() {
        return "Guerrero{" +
                "fuerza=" + fuerza +
                ", nombre='" + nombre + '\'' +
                ", vida=" + vida +
                '}';
    }

    @Override
    public void hablar(String mensaje) {

    }

    @Override
    public void moverse(int x, int y) {

    }

    @Override
    public void atacar(EntidadJuego objetivo) {

    }

    @Override
    public void recibirDanio(int cantidad) {

    }
}
