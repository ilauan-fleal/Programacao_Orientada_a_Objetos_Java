package OOP_6;



public class ContaBancaria {
    
    private int NumeroConta;
    private double Saldo;
    public String titular;

    //Definição de métodos para inserir dados:


    public void setNumeroConta(int NumeroConta){
        this.NumeroConta = NumeroConta;


    }


    
    public void setSaldo(double Saldo){
        this.Saldo = Saldo;
    }

    
    
    public void setTitular(String titular){
        this.titular = titular;
    }

    //Definição dos métodos, para obter os dados


    public int getNumeroConta(){
        return NumeroConta;

    }

    public double getSaldo(){
        return Saldo;
    }

    public String getTitular(){
        return titular;
    }

    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();
        conta.setNumeroConta(18227);
        conta.setSaldo(1789);
        conta.setTitular("Delta");
        System.out.println("O número da conta é de: " + conta.getNumeroConta());
        System.out.println("O valor do saldo da conta é de: " + conta.getSaldo());
        System.out.println("O titular da conta é: " + conta.getTitular());
        

        };



    }




