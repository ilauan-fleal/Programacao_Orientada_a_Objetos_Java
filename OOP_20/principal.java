package OOP_20;

import com.google.gson.*;


record pessoa(String nomenclatura, int idade, String cidade){}

public class principal{
    public static void main(String[] args) {
       
        String json = "{\"nomenclatura\":\"Delta\",\"idade\":27,\"cidade\":\"Rio de Janeiro\"}";



        Gson gson = new Gson(); //Criando objeto para a biblioteca Gson!
        pessoa Pessoa = gson.fromJson(json, pessoa.class);
        System.out.println("Obtenção de objeto pessoa: " + Pessoa);

    

    }
}