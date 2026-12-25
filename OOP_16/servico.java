package OOP_16;


public class servico implements Vendavel{
    @Override
    public double CalcularValorApagar(double valor, int quantidade){
        double precoFinal = valor * (double) quantidade;
        double precoComDesconto = precoFinal - (precoFinal * 0.40);
        return precoComDesconto;

    }
}

