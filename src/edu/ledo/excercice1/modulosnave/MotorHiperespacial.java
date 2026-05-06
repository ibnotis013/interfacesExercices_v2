package edu.ledo.excercice1;

public class MotorHiperespacial implements ModuloEspacial{

    private double combustible;

    public MotorHiperespacial(double combustible) {
        this.combustible = combustible;
    }

    public double getCombustible() {
        return combustible;
    }

    public void setCombustible(double combustible) {
        this.combustible = combustible;
    }

    @Override
    public void activar(){
    System.out.println("motores activandose, combustible restante" + combustible);
    combustible=combustible-1;
    }


    @Override
    public void desactivar(){}

    @Override
    public String obtenerEstado(){
        return "";
    }


}
