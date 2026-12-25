package OOP_14;

public class conversorTemperaturaPadrao implements conversorTemperatura{
    
    @Override
    public double CelsiusParaFahrenheit(double temperaturaCelsius){
        double temperaturaFahrenheit = 1.8 * temperaturaCelsius + 32;
        return temperaturaFahrenheit;

    }

    @Override
    public double FahrenheitParaCelsius(double temperaturaFahrenheit){
        double temperaturaCelsius = (double)(temperaturaFahrenheit - 32)/1.8;
        return temperaturaCelsius;

    }
}