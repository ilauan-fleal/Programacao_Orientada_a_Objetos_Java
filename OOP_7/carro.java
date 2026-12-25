package OOP_7;


public class carro{
    private String nomenclatura;
    private double precoMedioAno1;
    private double precoMedioAno2;
    private double precoMedioAno3;

    

    //DEFINIÇÃO DE MÉTODOS PARA INSERÇÃO:


    public void setNomenclatura(String nomenclatura){
        this.nomenclatura = nomenclatura;
    }



    public void DefinirPrecos(double precoMedioAno1, double precoMedioAno2, double precoMedioAno3){
        this.precoMedioAno1 = precoMedioAno1;
        this.precoMedioAno2 = precoMedioAno2;
        this.precoMedioAno3 = precoMedioAno3;
    }

    
    public void ExibirInformacoes(){
        System.out.println("Informações do modelo: " + nomenclatura);
        System.out.println("Valor do maior preço: " + CalculaMaiorPreco());
        System.out.println("Valor do menor preço: " + CalculaMenorPreco());

    }

    //Definindo métodos para calcular o menor e o maior preço, respectivamente:

    private double CalculaMenorPreco(){
        double menorPreco = precoMedioAno1;
        if(precoMedioAno2 < menorPreco){
            menorPreco = precoMedioAno2;
        }else if(precoMedioAno3 < menorPreco){
            menorPreco = precoMedioAno3;
        }else{
            menorPreco = precoMedioAno1;
        }
        return menorPreco;


    }

    private double CalculaMaiorPreco(){
       double maiorPreco = precoMedioAno3;
       if(precoMedioAno1 > maiorPreco){


        maiorPreco = precoMedioAno1;

    }
       else if(precoMedioAno2 > maiorPreco){

        maiorPreco = precoMedioAno2;
       
    }
      else{

        maiorPreco = precoMedioAno3;
      
    }

    return maiorPreco;


    
    }



}