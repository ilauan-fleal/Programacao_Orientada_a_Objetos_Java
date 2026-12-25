package OOP_10;


public class NumerosPrimos{
    public boolean VerificarNumeroPrimo(int n){
        if(n <= 1){
            return false;
        }

        for(int x  = 2; x * x <= n; x++){

            if(n % x == 0)

                return false;

                
            }

            return true;
        }


    public void listarPrimos(int ValorLimite){
        System.out.println("Números primos até o valor de: " + ValorLimite);
        for(int x = 2; x <= ValorLimite; x++){
            if(VerificarNumeroPrimo(x)){
                System.out.println(x + " ");
            }
        }
        System.out.println();

    }
    
    
    
    
}

