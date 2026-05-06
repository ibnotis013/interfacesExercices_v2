package edu.ledo.excercice1;

public class CanonDePlasma implements ModuloEspacial{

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
        municion=municion-1;
    }

    @Override
    public void desactivar() {

    }

    @Override
    public String obtenerEstado() {
        return "";
    }





}
