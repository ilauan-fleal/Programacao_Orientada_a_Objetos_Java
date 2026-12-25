package OOP_6;


public class Aluno{

    //Definição de atributos para a classe

    private String Nomenclatura;
    private double nota1;
    private double nota2;
    private double nota3;
    private double nota4;

    //Criando um construtor para a classe

    public Aluno(String Nomenclatura, double nota1, double nota2, double nota3, double nota4){
        this.Nomenclatura = Nomenclatura;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
        this.nota4 = nota4;

    }

    //Métodos para inserção de valores:

    public void setNomenclatura(String Nomenclatura){
        this.Nomenclatura = Nomenclatura;

    }

    public void setNota1(double nota1){
        this.nota1 = nota1;
    }

    public void setNota2(double nota2){
        this.nota2 = nota2;
    }

    public void setNota3(double nota3){
        this.nota3 = nota3;
    }

    public void setNota4(double nota4){
        this.nota4 = nota4;
    }

    //Definição dos métodos para obtenção de valores:

    public String getNomenclatura(){
        return Nomenclatura;
    }

    public double getMedia(){
        return (nota1 + nota2 + nota3 + nota4)/4;
    }

    //Bloco main:
    
    public static void main(String[] args) {
        Aluno aluno = new Aluno("A", 9.8, 9.7, 9.4, 8.7);
        System.out.println("O nome do aluno é: " + aluno.getNomenclatura());
        System.out.println(String.format("A média das notas do aluno é %.2f " , (double)aluno.getMedia()));


    }
}