package OOP_7;

public class principal {
    public static void main(String[] args){
        ModeloCarro NovoCarro = new ModeloCarro();
        NovoCarro.setNomenclatura("Modelo A98282");
        NovoCarro.setTipoModelo("Gama");
        NovoCarro.setPotenciaMotor(900);
        NovoCarro.DefinirPrecos(100000,200000,300000);
        NovoCarro.ExibirInformacoes();
        System.out.println("O tipo de modelo definido é: " + NovoCarro.getTipoModelo());
        System.out.println("A potência do motor é igual a: " + NovoCarro.getPotenciaMotor());

    }
  
    
}

