package OOP_9;

public class ContaBancaria{
    public double ValorSaldo;

    public void Sacar(double ValorSaque){
        
        if(ValorSaldo < ValorSaque){
            System.out.println("Não foi possível concluir a operação.");
            System.exit(1);
        }else{
            ValorSaldo -= ValorSaque;
        }

    }

    public void Depositar(double ValorDeposito){
        ValorSaldo += ValorDeposito;
    }


    


    public void ConsultarSaldo(){
        System.out.println("O valor do saldo é de R$ " + ValorSaldo);
    }
}

