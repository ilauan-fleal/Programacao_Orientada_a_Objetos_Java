import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;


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

        ArrayList<String> buscaPorArtista = new ArrayList<>();
        buscaPorArtista.add("Artista C");
        buscaPorArtista.add("Artista B");
        buscaPorArtista.add("Artista A"); 
        System.out.println(buscaPorArtista);   
        Collections.sort(buscaPorArtista);
        System.out.println("Depois da ordenação:");
        System.out.println(buscaPorArtista);
        System.out.println("Lista de títulos ordenados:");
        Collections.sort(ListaDeFilmes);
        System.out.println(ListaDeFilmes);
        ListaDeFilmes.sort(Comparator.comparing(titulo::getAnoDeLancamento));
        System.out.println("Agora, será observada a ordenação por ano de lançamento:\n");
        System.out.println(ListaDeFilmes);
    
    }
    

}