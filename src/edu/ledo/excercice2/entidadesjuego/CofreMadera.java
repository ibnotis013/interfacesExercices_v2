package edu.ledo.excercice2.entidadesjuego;

import edu.ledo.excercice2.interfaces.Daniable;

public class CofreMadera extends EntidadJuego implements Daniable {
    private int durabilidad;

    public CofreMadera(String nombre, int vida, int durabilidad) {
        super(nombre, vida);
        this.durabilidad = durabilidad;
    }

    public int getDurabilidad() {
        return durabilidad;
    }

    public void setDurabilidad(int durabilidad) {
        this.durabilidad = durabilidad;
    }

    @Override
    public String toString() {
        return "CofreMadera{" +
                "durabilidad=" + durabilidad +
                ", nombre='" + nombre + '\'' +
                ", vida=" + vida +
                '}';
    }

    @Override
    public void recibirDanio(int cantidad) {}

}
