//Classe filme


public class Filme extends titulo implements classificavel{
    
    //Definição dos atributos do objeto da classe! 
    //O encapsulamento ajuda a proteger um objeto de possíveis alterações indevidas.
    //Por isso, aqui, utiliza-se o modificador de acesso private!

    private String diretor;


    //Inicializando o construtor da classe:

    //CARACTERÍSTICAS:

    //O CONSTRUTOR É PÚBLICO E TEM O MESMO NOME DA CLASSE A QUE ELE PERTENCE E NÃO TEM VALOR DE RETORNO


    public Filme(String nomenclatura, int AnoDelancamento){
        super(nomenclatura, AnoDelancamento);

    }

    public String getDiretor(){
        return diretor;
    }


    public void setDiretor(String diretor){
        this.diretor = diretor;

    }

    @Override
    
    public int getClassificacao(){
        return (int) pegarMedia() / 2;
    }

    @Override

    public String toString(){

        return "Filme: " + this.getNomenclatura() + " ( " + this.getAnoDeLancamento() + " ) ";

    }


    


}


