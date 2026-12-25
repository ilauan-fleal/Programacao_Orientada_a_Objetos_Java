package OOP_6;



public class Livro{
    private String titulo;
    private String autor;

    //Métodos para inserir os dados:

    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public void setAutor(String autor){
        this.autor = autor;

    }

    //Métodos para obtenção dos dados:

    public void ExibirDetalhes(){
        System.out.println("TÍTULO DA OBRA: " + titulo);
        System.out.println("NOME DO AUTOR: " + autor);
    }

    public static void main(String[] args) {
        Livro livro = new Livro();
        livro.setTitulo("Livro Beta");
        livro.setAutor("Alpha");
        livro.ExibirDetalhes();


    }

}