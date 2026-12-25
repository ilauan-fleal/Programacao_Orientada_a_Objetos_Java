package OOP_15;

public class principal{
    public static void main(String[] args) {
        Livro livro = new Livro();
        ProdutoFinal produto = new ProdutoFinal();
        System.out.println("O valor do produto com taxa é R$ " + livro.CalcularValorFinal(40));
        System.out.println("O valor do produto com desconto é de " + livro.CalcularValorDesconto(40));
        System.out.println("O valor do produto com taxa é R$ " + produto.CalcularValorFinal(80));
        System.out.println("O valor do produto com desconto é R$ " + produto.CalcularValorDesconto(80));
    }
}