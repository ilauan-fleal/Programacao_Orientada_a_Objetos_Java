package OOP_18;


public class produto{
    private String Nomenclatura;
    private double Preco;
    private int Quantidade;
    
   
    
    //Construtor da classe:

    public produto(String Nomenclatura, double Preco, int Quantidade){

        this.setNomenclatura(Nomenclatura);
        this.setPreco(Preco);
        this.setQuantidade(Quantidade);

    }

    //Definindo os objetos para a classe

  

    public void setNomenclatura(String Nomenclatura){
        this.Nomenclatura = Nomenclatura;
    }

    public String getNomenclatura(){
        return Nomenclatura;
    }

    public void setPreco(double Preco){
        this.Preco = Preco;

    }

    public double getPreco(){
        return Preco;
    }

    public void setQuantidade(int Quantidade){
        this.Quantidade = Quantidade;

    }

    public int getQuantidade(){
        return Quantidade;
    }
    
    @Override
    public String toString(){
        return "O nome do produto é: " + this.getNomenclatura() + " o preço do produto é: " + this.getPreco() + " a quantidade é de: " + this.getQuantidade();
    }


}