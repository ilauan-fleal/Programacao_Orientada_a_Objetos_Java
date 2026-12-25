package OOP_16;

public class principal{
    public static void main(String[] args){
        produto Produto = new produto();
        servico Servico = new servico(); 
        System.out.println("O valor a pagar pelo produto: R$ " + Produto.CalcularValorApagar(30.00, 20));
        System.out.println("O valor a pagar pelo serviço: R$ " + Servico.CalcularValorApagar(30, 20));


        
    }
    
}