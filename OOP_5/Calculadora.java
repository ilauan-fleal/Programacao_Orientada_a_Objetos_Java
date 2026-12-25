package OOP_5;

import java.lang.Math;

public class Calculadora {
    
    //Método capaz de receber um número e em seguida elevá-lo ao cubo:

    public int ReceberNumero(int valor){
        int x = (int)Math.pow(valor , 2);
        return x;




    }

    public static void main(String[] args){
        Calculadora calculadora = new Calculadora();

        System.out.println(calculadora.ReceberNumero(8));
    }



}



