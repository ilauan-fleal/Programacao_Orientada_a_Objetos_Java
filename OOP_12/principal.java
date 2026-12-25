package OOP_12;


public class principal{
    public static void main(String[] args) {
        CalculadoraSalaRetangular  calculadora = new CalculadoraSalaRetangular();
        System.out.println("A área da sala para os parâmetros informados é de: " + calculadora.CalcularAreaRetangular(10, 20));
        System.out.println("O perímetro da sala retangular para os parâmetros informados é de: " + calculadora.CalcularPerimetroRetangular(10, 20));
    }
}

