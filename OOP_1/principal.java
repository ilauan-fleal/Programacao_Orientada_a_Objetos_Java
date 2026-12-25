

public class principal {

    public static void main(String[] args) {


        Filme meuFilme = new Filme();
        meuFilme.setNomenclatura("Delta");
        meuFilme.setAnoDeLancamento(1987);
        meuFilme.setDuracaoEmMinutos(360);
        meuFilme.exibeFichaTecnica();
        meuFilme.Avalia(7);
        meuFilme.Avalia(7);
        meuFilme.Avalia(7);
        System.out.println("O total de avaliações obtidas: " + meuFilme.getTotalDeAvaliacoes());
        System.out.println("Obtenção de média: " + meuFilme.pegarMedia());


        Serie lost = new Serie();
        lost.setTemporada(10);
        lost.setEpisodiosPorTemporada(20);
        lost.setminutosPorEpisodio(30);
        System.out.println("A duração da série é: " + lost.getDuracaoEmMinutos());


        Filme outroFilme = new Filme();
        outroFilme.setNomenclatura("Alpha");
        outroFilme.setAnoDeLancamento(1997);
        outroFilme.setDuracaoEmMinutos(400);
       
        outroFilme.exibeFichaTecnica();
        outroFilme.Avalia(7);
        outroFilme.Avalia(7);
        outroFilme.Avalia(7);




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





    }
}