package OOP_9;

public class ContaCorrente extends ContaBancaria{

    //Sobrescrita de método!
    @Override
    public void ConsultarSaldo(){
        ValorSaldo -= ValorSaldo * 0.20; //Desconto de 20% , referente ao valor da tarifa!
        System.out.println("O valor do saldo é de R$ " + ValorSaldo);
    }
    
}