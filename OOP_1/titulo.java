

public class titulo implements Comparable<titulo>{

    private  String nomenclatura;
    private int AnoDelancamento;
    private boolean IncluidoNoPlano;
    private double SomaAvaliacao;
    private int TotalDeAvaliacoes;
    private int DuracaoEmMinutos;

    public titulo(String nomenclatura, int AnoDelancamento){
        this.setNomenclatura(nomenclatura);
        this.setAnoDeLancamento(AnoDelancamento);

    }

    public double getSomaAvaliacao(){
        return SomaAvaliacao;
    }

    //Inserção de valor:



    public void setNomenclatura(String nomenclatura){
        this.nomenclatura = nomenclatura;
    }

    public void setAnoDeLancamento(int AnoDelancamento){
        this.AnoDelancamento = AnoDelancamento;
    }

    public void setIncluidoNoPlano(boolean IncluidoNoPlano){
        this.IncluidoNoPlano = IncluidoNoPlano;
    }

    public void setDuracaoEmMinutos(int DuracaoEmMinutos){
        this.DuracaoEmMinutos = DuracaoEmMinutos;


    }


    //Obtenção de valor:

    public String getNomenclatura(){
        return nomenclatura;

    }

    public int getAnoDeLancamento(){
        return AnoDelancamento;
    }

    public boolean getIncluidoNoPlano(){
        return IncluidoNoPlano;
    }

    public int getDuracaoEmMinutos(){
        return DuracaoEmMinutos;
    }
    
    public int getTotalDeAvaliacoes(){
        return TotalDeAvaliacoes;
    }

    //Outros métodos:

    public void exibeFichaTecnica(){
        System.out.println("Nome do Filme " + nomenclatura);
        System.out.println("Ano de lançamento " + AnoDelancamento);

    }

    public void Avalia(double nota){
        SomaAvaliacao += nota; 
        TotalDeAvaliacoes++;
        
    }

    public double pegarMedia(){
        return SomaAvaliacao/TotalDeAvaliacoes;
        
    }


    @Override
    public int compareTo(titulo outro){

        return this.getNomenclatura().compareTo(outro.getNomenclatura()); 
    
    }


}