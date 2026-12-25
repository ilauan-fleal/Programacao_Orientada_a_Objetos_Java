package OOP_13;

public class tabuada implements mostrarTabuada{
    private int numero;
    @Override
    public void GerarTabuada(int valor){
        this.numero = valor;
        for(int i = 0; i <= 10; i++){
            System.out.println(numero + " * " + i + "=" + numero * i);
        }

    }
}

