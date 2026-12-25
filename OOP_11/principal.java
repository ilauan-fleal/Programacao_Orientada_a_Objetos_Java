package OOP_11;

public class principal{
    public static void main(String[] args) {
        ConversorDeMoeda conversor = new ConversorDeMoeda();
        System.out.println("O valor inserido em dólar, convertido para real é igual a : R$ " + conversor.getValorConvertido(20));

    }
}
