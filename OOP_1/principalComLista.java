import java.util.ArrayList;

public class principalComLista{
    public static void main(String[] args) {

        Filme meuFilme = new Filme("Alpha", 2000);
        meuFilme.Avalia(9.00);
        Filme outroFilme = new Filme("Beta", 2001);
        outroFilme.Avalia(8.00);
        var filmeMisterioso = new Filme("Gama", 2020);
        filmeMisterioso.Avalia(7.00);
        Serie lost = new Serie("Lost", 2019);
        lost.Avalia(9.00);


        ArrayList<titulo> ListaDeFilmes = new ArrayList<>();
        ListaDeFilmes.add(meuFilme);
        ListaDeFilmes.add(filmeMisterioso);
        ListaDeFilmes.add(outroFilme);
        ListaDeFilmes.add(lost);

        //Laço de iteração

        for(titulo y: ListaDeFilmes){
            System.out.println(y.getNomenclatura());
            if(y instanceof Filme filme){
                System.out.println("A classificação: " + filme.getClassificacao());
            }
        }
    }
    

}