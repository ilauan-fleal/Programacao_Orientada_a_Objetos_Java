package OOP_15;


public class Livro implements CalcularPrecoFinal{
    
    @Override
    public double CalcularValorFinal(double Valor){
        double ValorComTaxa = Valor + (Valor * 0.20);
        return ValorComTaxa;
    }

    @Override
    public double CalcularValorDesconto(double Valor){
        double ValorComDesconto = Valor - (Valor * 0.10);
        return ValorComDesconto;
    }
    
}