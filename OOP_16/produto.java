package OOP_16;

public class produto implements Vendavel{
    @Override
    public double CalcularValorApagar(double valor, int quantidade){
        double precoFinal = valor * (double) quantidade;
        double precoComDesconto = precoFinal - (precoFinal * 0.20);
        return precoComDesconto;

    }
}

