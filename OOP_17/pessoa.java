package OOP_17;

public class pessoa{

    
    private String nomenclatura;
    private int idade;


    @Override

    public String toString(){
        return "O nome da pessoa é: " + this.nomenclatura + " e a sua respectiva idade é: " + this.idade;
    }

    //Métodos para inserção e obtenção de dados:

    public void setNomenclatura(String nomenclatura){
        this.nomenclatura = nomenclatura;
    }

    public void setIdade(int idade){
        this.idade = idade;
    }

    public String getNomenclatura(){
        return nomenclatura;
    }

    public int getIdade(){
        return idade;
    }



}

