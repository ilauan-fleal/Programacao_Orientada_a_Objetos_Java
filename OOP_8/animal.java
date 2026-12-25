package OOP_8;

public class animal{
    
    private String Nome;
    private int Idade;

    public void setNome(String Nome){
        this.Nome = Nome;

    }

    public void setIdade(int Idade){
        this.Idade = Idade;
    }

    //Obtenção de dados:

    public String getNomenclatura(){
        return Nome;

    }

    public int getIdade(){
        return  Idade;
    }

    //Método, no qual será sobrescrito:

    public void EmitirSom(){
        System.out.println("Emissão de som particular.");
    }



}

