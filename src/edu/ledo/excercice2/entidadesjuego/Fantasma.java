package edu.ledo.excercice2.entidadesjuego;

import edu.ledo.excercice2.interfaces.Atacante;
import edu.ledo.excercice2.interfaces.Movible;

public class Fantasma extends EntidadJuego implements Movible, Atacante {

    private int edad;

    public Fantasma(String nombre, int vida, int edad) {
        super(nombre, vida);
        this.edad = edad;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    @Override
    public String toString() {
        return "Fantasma{" +
                "edad=" + edad +
                ", nombre='" + nombre + '\'' +
                ", vida=" + vida +
                '}';
    }

    @Override
    public void atacar(EntidadJuego objetivo) {
        objetivo.setVida(objetivo.getVida() -5);
    }

    @Override
    public void moverse(int x, int y) {

    }


}
