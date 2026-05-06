package edu.ledo.excercice2.entidadesjuego;

public abstract class EntidadJuego {

    protected String nombre;
    protected int vida;

    public EntidadJuego(String nombre, int vida) {
        this.nombre = nombre;
        this.vida = vida;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    @Override
    public String toString() {
        return "EntidadJuego{" +
                "nombre='" + nombre + '\'' +
                ", vida=" + vida +
                '}';
    }
}
