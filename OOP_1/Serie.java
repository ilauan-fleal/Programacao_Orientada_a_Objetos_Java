

public class Serie extends titulo {
    private int temporada;
    private boolean ativa;
    private int episodiosPorTemporada;
    private int minutosPorEpisodio;

    public Serie(String nomenclatura, int AnoDelancamento){
        super(nomenclatura, AnoDelancamento);

    }
    
    //Funções para inserção de valores:



    public void setTemporada(int temporada){
        this.temporada = temporada;
    }

    public void setAtiva(boolean ativa){
        this.ativa = ativa;
    }

    public void setEpisodiosPorTemporada(int episodiosPorTemporada){
        this.episodiosPorTemporada = episodiosPorTemporada;
    }

    public void setminutosPorEpisodio(int minutosPorEpisodio){
        this.minutosPorEpisodio = minutosPorEpisodio;
    }

    //Função para obtenção de valores:

    public int getTemporada(){
        return temporada;
    }

    public boolean getAtiva(){
        return ativa;
    }

    public int getEpisodiosPorTemporada(){
        return episodiosPorTemporada;

    }

    public int getMinutosPorEpisodio(){
        return minutosPorEpisodio;
    }


    //Sobrescrita de método:

    @Override
    public int getDuracaoEmMinutos(){
        return temporada * episodiosPorTemporada * minutosPorEpisodio;
    }

    @Override
    public String toString(){
        return "Série" + this.getNomenclatura() + "(" + this.getAnoDeLancamento() + ")"; 
    }


}