

package OOP_9;

public class principal {
    public static void main(String[] args){
        
        ContaCorrente conta_corrente = new ContaCorrente();   
        conta_corrente.Depositar(2000);
        conta_corrente.Sacar(400);      
        conta_corrente.ConsultarSaldo();


    }

     
}

