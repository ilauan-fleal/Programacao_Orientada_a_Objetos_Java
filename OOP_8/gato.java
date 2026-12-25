package OOP_8;


public class gato extends animal {
    private String TipoFelino;

    public void SetTipoFelino(String TipoFelino){
        this.TipoFelino = TipoFelino;
    }
    
    public String getTipoFelino(){
        return TipoFelino;
    }

    public void ArranharMoveis(){
        System.out.println("Com certeza!");
    }

    //Sobrescrita de método:

    
    @Override
    public void EmitirSom(){
        System.out.println("Miau Miau Miau.");
    }

    
} 

