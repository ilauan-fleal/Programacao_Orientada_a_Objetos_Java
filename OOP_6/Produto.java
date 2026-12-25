package OOP_6;


public class Produto{

    //Definição dos atributos da classe:

    private String nomenclatura;
    private double preco;

    //Definição de método , para inserção de nome:

    public void setNomenclatura(String nomenclatura){
        this.nomenclatura = nomenclatura;

    }

    public void setPreco(double preco){
        this.preco = preco;

    }

    //Definição de métodos, para obtenção de dados:

    public String getNomenclatura(){
        return nomenclatura;

    }

    public double getPreco(){
        return preco;
    }

    public double getDesconto(double ValorPercentual){
        double valorNovo = preco -  ((ValorPercentual/100) * preco);
        return valorNovo;


    }

    public static void main(String[] args) {
        Produto produto = new Produto();
        produto.setNomenclatura("Delta");
        produto.setPreco(32.70);
        System.out.println("Nome  do produto: " + produto.getNomenclatura());
        System.out.println(String.format("Preço do produto: R$ %.2f" , produto.getPreco()));
        System.out.println(String.format("Preço com desconto: R$ %.2f", produto.getDesconto(20)));

    }

}