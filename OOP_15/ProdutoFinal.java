package OOP_15;

public class ProdutoFinal implements CalcularPrecoFinal{
    @Override
    public double CalcularValorFinal(double Valor){
        double ValorComTaxa = Valor + (Valor * 0.30);
        return ValorComTaxa;
    }

    @Override
    public double CalcularValorDesconto(double Valor){
        double ValorComDesconto = Valor - (Valor * 0.25);
        return ValorComDesconto;
    }
}