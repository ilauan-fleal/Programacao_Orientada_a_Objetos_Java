package OOP_11;


public class ConversorDeMoeda implements ConversorDeDolar{
    private double ValorReal;

    @Override

    public double getValorConvertido(double valor){
        
        ValorReal += valor * 5.65;
        return ValorReal;

    }



}
