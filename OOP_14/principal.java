package OOP_14;


public class principal{
    public static void main(String[] args) {
        conversorTemperaturaPadrao conversor = new conversorTemperaturaPadrao();
        System.out.println("O valor da temperatura em Fahrenheit, para o valor inserido é: " + conversor.CelsiusParaFahrenheit(20));
        System.out.println(String.format("O valor da temperatura em Celsius, para o valor inserido é: %.2f", conversor.FahrenheitParaCelsius(120)));        
    }
}