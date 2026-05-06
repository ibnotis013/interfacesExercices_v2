package edu.ledo.excercice1.modulosnave;

import edu.ledo.excercice1.interfaces.ModuloEspacial;

public class MotorHiperespacial implements ModuloEspacial {

    private final double COMBUSTIBLEARRANQUE = 0.05;
    private double combustible;

    private double consumoArranque;

    public MotorHiperespacial(double combustible) {
        this.combustible = combustible;
        this.consumoArranque = calcularConsumoArranque();
    }

    public double getCombustible() {
        return combustible;
    }

    public double getConsumoArranque() {
        return consumoArranque;
    }

    public void setCombustible(double combustible) {
        this.combustible = combustible;
    }

    @Override
    public void activar() {
        System.out.println("motores activandose, combustible restante" + combustible);
/*
        for (int i = (int) combustible; 0 <= combustible; i--) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            combustible = combustible - 1;
            System.out.println("consumiendo combustible, cantidad actial "+combustible);
        }
        */

        boolean arrancado = false;
        double combustibleInicio=combustible;
        while (!arrancado) {
            combustible -= 0.2;
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("consumiendo combustible, cantidad actial " + combustible);
            if (combustibleInicio - consumoArranque >= combustible) {
                arrancado = true;
            }

        }


    }

    @Override
    public void desactivar() {


    }

    @Override
    public String obtenerEstado() {
        return "";
    }


    public double calcularConsumoArranque() {
        return combustible * COMBUSTIBLEARRANQUE;
    }


}
