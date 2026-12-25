package OOP_12;

public class CalculadoraSalaRetangular implements CalculoGeometrico{
    private double altura;
    private double largura;
    
    @Override
    public double CalcularAreaRetangular(double altura, double largura){
        this.altura = altura;
        this.largura = largura;
        
        double Area = this.altura * this.largura;
        return Area;
    };

    @Override

    public double CalcularPerimetroRetangular(double altura, double largura){
        this.altura = altura;
        this.largura = largura;
        double Perimetro = 2 * altura + 2 * largura;
        return Perimetro;

    }


}
