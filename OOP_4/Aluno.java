package OOP_4;

public class Aluno{
    String nomenclatura;
    int idade;
    int Numero_Matricula;
    
    //Definindo método para a classe

    void ExibirDados(){
        System.out.println("O nome do aluno é: " + nomenclatura);
        System.out.println("A idade do aluno é: " + idade);
        System.out.println("O número de matrícula do aluno é: " + Numero_Matricula);
    }

    public static void main(String[] args){
        Aluno aluno = new Aluno();
        aluno.nomenclatura = "Delta";
        aluno.idade = 27;
        aluno.Numero_Matricula = 29828292;
        aluno.ExibirDados();
        
    }
}

