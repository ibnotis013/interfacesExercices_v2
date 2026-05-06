package edu.ledo.excercice1.modulosnave;

import edu.ledo.excercice1.interfaces.ModuloEspacial;

public class CanonDePlasma implements ModuloEspacial {

    private int municion;

    public CanonDePlasma(int municion) {
        this.municion = municion;
    }

    public int getMunicion() {
        return municion;
    }

    public void setMunicion(int municion) {
        this.municion = municion;
    }

    @Override
    public void activar() {
        System.out.println("activando el canon de plasma y disparando, municion: "+municion);
        municion=municion-10;
    }

    @Override
    public void desactivar() {

    }

    @Override
    public String obtenerEstado() {
        return "";
    }





}
