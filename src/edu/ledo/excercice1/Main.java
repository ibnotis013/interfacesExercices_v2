package edu.ledo.excercice1;

import edu.ledo.excercice1.modulosnave.CanonDePlasma;
import edu.ledo.excercice1.modulosnave.GeneradorDeEscudos;
import edu.ledo.excercice1.modulosnave.MotorHiperespacial;
import edu.ledo.excercice1.naves.NaveExploradora;

public class Main {
    static void main() {



    NaveExploradora nave1 = new NaveExploradora();


    MotorHiperespacial motor1 = new MotorHiperespacial(70.0);


/*    CanonDePlasma canon1=new CanonDePlasma(100);
    CanonDePlasma canon2=new CanonDePlasma(80);

    GeneradorDeEscudos generador1=new GeneradorDeEscudos(90);

    nave1.instalarModulo(canon1);
    nave1.instalarModulo(canon2);
    nave1.instalarModulo(generador1);*/
    nave1.instalarModulo(motor1);

    nave1.activarProtocoloCombate();

}





}
