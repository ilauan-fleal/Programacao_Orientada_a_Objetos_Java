package OOP_10;

public class principal{
    public static void main(String[] args){
        VerificarPrimo primo = new VerificarPrimo();
        GerarPrimo NovoPrimo = new GerarPrimo();
        primo.VerificarPrimalidade(10);
        System.out.println("O próximo primo gerado depois de " + 11 + " é igual a: " + NovoPrimo.GerarNumeroPrimo(11));
        primo.listarPrimos(30);

        


    }
}