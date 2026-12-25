

package OOP_6;

public class IdadePessoa {

    private String Nomenclatura;
    private int Idade;

    //Métodos , para inserção de dados:

    public void setNomenclatura(String Nomenclatura){
        this.Nomenclatura = Nomenclatura;


    }

    public void setIdade(int Idade){
        this.Idade = Idade;
    }

    //Métodos, para obtenção de dados:

    public String getNomenclatura(){
        return Nomenclatura;

    }
    

    public int getIdade(){
        return Idade;
    }

    //Método para verificar idade:

    public void VerificaIdade(int valor){
        if(valor > 18){
            System.out.println("Cidadão(a) maior de idade.\n");
        }else{
            System.out.println("Cidadão(a) menor de idade.\n");
        }

    }


    public static void main(String[] args) {
        IdadePessoa dado = new IdadePessoa();
        dado.setNomenclatura("Alpha");
        dado.setIdade(27);
        System.out.println("O nome da pessoa é:  " + dado.getNomenclatura());
        System.out.println("A idade da pessoa é: " + dado.getIdade());
        dado.VerificaIdade(27);


    }
}