
public class Episodio implements classificavel{
    private int Numero;
    private String Nomenclatura;
    private Serie serie;
    private int TotalVisualizacoes;


    public int getTotalVisualizacoes(){
        return TotalVisualizacoes;
    }

    public void setTotalVisualizacoes(int TotalVisualizacoes){
        this.TotalVisualizacoes = TotalVisualizacoes;
    }

    public void setNumero(int Numero){
        this.Numero = Numero;

    }

    public int getNumero(){
        return Numero;
    }

    public void setNomenclatura(String Nomenclatura){
        this.Nomenclatura = Nomenclatura;
    }

    public String getNomenclatura(){
        return Nomenclatura;
    }


    public Serie getSerie(){
        return serie;
    }

    public void setSerie(Serie serie){
        this.serie = serie;
        

    }

    @Override

    public int getClassificacao(){
        if(TotalVisualizacoes > 100){
            return 4;
        }
        return 2;
    }
  



}

