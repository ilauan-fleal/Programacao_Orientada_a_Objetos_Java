package OOP_17;

import java.util.ArrayList;


public class principal{
    public static void main(String[] args) {
        pessoa Pessoa = new pessoa();
        Pessoa.setNomenclatura("Alpha");
        Pessoa.setIdade(26);
        pessoa OutraPessoa = new pessoa();
        OutraPessoa.setNomenclatura("Beta");
        OutraPessoa.setIdade(27);
        pessoa NovaPessoa = new pessoa();
        NovaPessoa.setNomenclatura("Gama");
        NovaPessoa.setIdade(28);
        
        ArrayList<pessoa> ListaDePessoas = new ArrayList<>();
        ListaDePessoas.add(Pessoa);
        ListaDePessoas.add(OutraPessoa);
        ListaDePessoas.add(NovaPessoa);
        System.out.println("Nome da primeira pessoa: " + ListaDePessoas.get(0).getNomenclatura());
        System.out.println("Idade da primeira pessoa: " + ListaDePessoas.get(0).getIdade());
        System.out.println("Nome da segunda pessoa: " + ListaDePessoas.get(1).getNomenclatura());
        System.out.println("Idade da segunda pessoa: " + ListaDePessoas.get(1).getIdade());
        System.out.println("Nome da terceira pessoa: " + ListaDePessoas.get(2).getNomenclatura());
        System.out.println("Idade da terceira pessoa: " + ListaDePessoas.get(2).getIdade());
        System.out.println("O tamanho total da lista é: " + ListaDePessoas.size());
    }
}