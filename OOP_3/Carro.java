package OOP_3;

public class Carro {
	
	//Definindo os atributos da classe!
	
	
	String modelo;
	int ano;
	String cor;
	
	//Definindo método para a classe!

	void ExibirFichaTecnica() {
		System.out.println("O modelo do carro é: " + modelo);
		System.out.println("O ano de lançamento do carro é: " + ano);
		System.out.println("A cor padrão de fábrica do carro é: " + cor);
		
	}
	
	
	
	int CalcularIdade(int AnoCarro) {
		int anoAtual = 2026;
		int idade = anoAtual - AnoCarro;
		return idade;
		
	}



	public static void main(String[] args) {
		Carro carro = new Carro();
		carro.modelo = "Alpha";
		carro.ano = 2018;
		carro.cor = "Azul";
		
		carro.ExibirFichaTecnica();
		System.out.println("A idade do carro é: " + carro.CalcularIdade(carro.ano));
		
		
		
	}
	

}
