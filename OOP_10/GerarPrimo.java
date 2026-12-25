package OOP_10;

public class GerarPrimo extends NumerosPrimos{
    public int GerarNumeroPrimo(int n){
        int ProximoPrimo = n + 1;
        if (!VerificarNumeroPrimo(ProximoPrimo)){
            ProximoPrimo++;
        }

        return ProximoPrimo;
    }
}


