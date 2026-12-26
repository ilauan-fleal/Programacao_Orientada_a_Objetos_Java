package OOP_18;


public class produtoPerecivel extends produto{

    private int DataDeValidade;
    
    //Construtor

    public produtoPerecivel(String Nomenclatura, double Preco, int Quantidade, int DataDeValidade){
        super(Nomenclatura, Preco, Quantidade);
        this.DataDeValidade = DataDeValidade;
    }

    //Definição de métodos:

    public void setDataDeValidade(int DataDeValidade){
        this.DataDeValidade = DataDeValidade;

    }

    public int getDataDeValidade(){
        return DataDeValidade;
    }




}