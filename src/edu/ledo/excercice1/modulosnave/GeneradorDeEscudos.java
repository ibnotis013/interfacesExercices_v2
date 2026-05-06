package edu.ledo.excercice1.modulosnave;

import edu.ledo.excercice1.interfaces.ModuloEspacial;

public class GeneradorDeEscudos implements ModuloEspacial {

    private int nivelEnergia;

    public GeneradorDeEscudos(int nivelEnergia) {
        this.nivelEnergia=comprobarEnergiaCorrecta(nivelEnergia);
    }

    public int getNivelEnergia() {
        return nivelEnergia;
    }

    public void setNivelEnergia(int nivelEnergia) {
     this.nivelEnergia=comprobarEnergiaCorrecta(nivelEnergia);
    }



    @Override
    public String obtenerEstado(){
        return "";
    }
    @Override
    public void activar(){
        System.out.println("desplegando barrera protectora, nivel de energia "+nivelEnergia);
    }

    @Override
    public void desactivar(){}

    public int comprobarEnergiaCorrecta(int nivelEnergia){

        if(nivelEnergia>=0&&nivelEnergia<=100){

            return nivelEnergia;
        }
        System.out.println("la energia se ha introducido con un valor no valido, poniendo energua por defecto (50)");
        return 50;
    }

}
