import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;


public class principalComBusca{
    public static void main(String[] args) throws IOException,InterruptedException{

        //Primeiro programa em Java com integração de API.

        //Estrutura de URL:

        //http://www.omdbapi.com/?t=nome_do_filme&apikey=chave




        Scanner leitura = new Scanner(System.in);
        System.out.println("Digite um filme para a busca:\n");
        String buscar = leitura.nextLine();
        System.out.println("Agora, digite a sua API key:\n");
        String chave = leitura.nextLine();

        String endereco = "http://www.omdbapi.com/?t=" + buscar + "&apikey=" + chave;

        HttpClient cliente = HttpClient.newHttpClient();
        HttpRequest solicitacao = HttpRequest.newBuilder().uri(URI.create(endereco)).build();
        HttpResponse<String> resposta = cliente.send(solicitacao, HttpResponse.BodyHandlers.ofString());
        String Json = resposta.body();
        System.out.println(Json);
        Gson gson = new GsonBuilder().setFieldNamingPolicy(FieldNamingPolicy.UPPER_CAMEL_CASE).create();
        tituloOmdb meuTituloOmdb = gson.fromJson(Json, tituloOmdb.class);
        System.out.println("Título já convertido:\n");
        System.out.println(meuTituloOmdb);
        leitura.close();
        


    }
}