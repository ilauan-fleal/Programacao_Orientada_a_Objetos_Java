package OOP_8;

public class cachorro extends animal{
    private String Raca;

    public void SetRaca(String Raca){
        this.Raca = Raca;
    }

    public String getRaca(){
        return Raca;
    }

    public void AbanarCauda(){
        System.out.println("Correto");
    }

    //Sobrescrita de método:

    @Override
    public void EmitirSom(){
        System.out.println("AU AU AU");
    }


}




