

package OOP_7;

public class ModeloCarro extends carro{
    private String TipoModelo;
    private int PotenciaMotor;

    public void setTipoModelo(String TipoModelo){
        this.TipoModelo = TipoModelo;
    }

    public void setPotenciaMotor(int PotenciaMotor){
        this.PotenciaMotor = PotenciaMotor;
    }

    //Obtenção dos valores:

    public String getTipoModelo(){
        return TipoModelo;
    }

    public int getPotenciaMotor(){
        return PotenciaMotor;
    }

    




    
}