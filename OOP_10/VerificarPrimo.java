package OOP_10;

public class VerificarPrimo extends NumerosPrimos{
    public void VerificarPrimalidade(int n){
        if(VerificarNumeroPrimo(n)){
            System.out.println("O número é primo.\n");
        }else{
            System.out.println("Não é primo.\n");
        }

    }

}