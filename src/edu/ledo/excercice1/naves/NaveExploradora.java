package edu.ledo.excercice1.naves;

import edu.ledo.excercice1.interfaces.ModuloEspacial;

import java.util.ArrayList;
import java.util.List;

public class NaveExploradora {

    private List<ModuloEspacial> ranurasDeHardware=new ArrayList<ModuloEspacial>();


    public void instalarModulo(ModuloEspacial m){
        ranurasDeHardware.add(m);
    }

    public void activarProtocoloCombate(){
        for (ModuloEspacial m : ranurasDeHardware){
            m.activar();
        }
    }


}
