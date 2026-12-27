import java.util.ArrayList;


public class principal {

    public static void main(String[] args) {


        Filme meuFilme = new Filme("Alpha", 2000);
        //meuFilme.setNomenclatura("Delta");
        //meuFilme.setAnoDeLancamento(1987);
        meuFilme.setDuracaoEmMinutos(360);
        meuFilme.exibeFichaTecnica();
        meuFilme.Avalia(7.00);
        meuFilme.Avalia(7.00);
        meuFilme.Avalia(7.00);
        System.out.println("O total de avaliações obtidas: " + meuFilme.getTotalDeAvaliacoes());
        System.out.println("Obtenção de média: " + meuFilme.pegarMedia());


        Serie lost = new Serie("Lost", 2019);
        lost.setTemporada(10);
        lost.setEpisodiosPorTemporada(20);
        lost.setminutosPorEpisodio(30);
        lost.Avalia(8.00);
        lost.Avalia(9.00);
        lost.Avalia(7.00);
        System.out.println("A duração da série é: " + lost.getDuracaoEmMinutos());


        Filme outroFilme = new Filme("Beta", 2001);
        //outroFilme.setNomenclatura("Alpha");
        outroFilme.setAnoDeLancamento(1997);
        outroFilme.setDuracaoEmMinutos(400);
       
        outroFilme.exibeFichaTecnica();
        outroFilme.Avalia(7.00);
        outroFilme.Avalia(7.00);
        outroFilme.Avalia(7.00);




        calculadora Calculadora = new calculadora();
        Calculadora.incluiFilme(meuFilme);
        Calculadora.incluiFilme(outroFilme);
        System.out.println(Calculadora.getTempoTotal());


        FiltroRecomendacao filtro = new FiltroRecomendacao();
        filtro.filtra(meuFilme);

        Episodio episodio = new Episodio();
        episodio.setNumero(1);
        episodio.setSerie(lost);
        episodio.setTotalVisualizacoes(300);
        filtro.filtra(episodio);

        Filme filmeMisterioso = new Filme("Gama", 2020);
        filmeMisterioso.setDuracaoEmMinutos(180);
        //filmeMisterioso.setNomenclatura("Sigma");
        filmeMisterioso.setAnoDeLancamento(2004);
        filmeMisterioso.Avalia(10);

        ArrayList<Filme> ListaDeFilmes = new ArrayList<>();
        ListaDeFilmes.add(meuFilme);
        ListaDeFilmes.add(filmeMisterioso);
        ListaDeFilmes.add(outroFilme);
        System.out.println("Tamanho da lista: " + ListaDeFilmes.size());
        System.out.println("Primeiro filme: " + ListaDeFilmes.get(0).getNomenclatura());
        System.out.println(ListaDeFilmes); 

       









    }
}