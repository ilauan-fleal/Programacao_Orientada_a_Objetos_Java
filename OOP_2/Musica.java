public class Musica {
    String titulo;
	String NomeArtista;
	int AnoLancamento;
    double SomaAvaliacao;
	int totalAvaliacao;
	
	//Definindo métodos para as classes!
	
	void ExibirFichaTecnica() {
		System.out.println("Nome da música:    " + titulo);
		System.out.println("Nome do artista:   " + NomeArtista);
		System.out.println("Ano de lançamento: " + AnoLancamento);
		
		
	}
	
	void Avaliar(double nota) {
		SomaAvaliacao += nota;
		totalAvaliacao++;
		
		
	}
	
	Double CalcularMedia() {
		return SomaAvaliacao/totalAvaliacao; 
	}


	public static void main(String[] args) {
		
		
		Musica musica = new Musica();
		
		
		musica.titulo = "Nova obra";
		musica.AnoLancamento = 2022;
		musica.NomeArtista = "Alpha";
		musica.ExibirFichaTecnica();
		
		musica.Avaliar(10.00);
		musica.Avaliar(9.00);
		musica.Avaliar(8.00);
		System.out.println(musica.SomaAvaliacao);
		System.out.println("A média de avaliação do filme é " + musica.CalcularMedia());
		
		
		
		
		
		
		
	}
    
}
