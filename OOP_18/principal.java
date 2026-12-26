package OOP_18;

import java.util.ArrayList;

public class principal{
    public static void main(String[] args){
        produto NovoProduto = new produto("Alpha", 23.40, 10);
        produto SegundoProduto = new produto("Beta", 40.50, 20);
        produto TerceiroProduto = new produto("Gama", 60.50, 30);

        produtoPerecivel Produtoperecivel = new produtoPerecivel("Delta", 12, 30, 40);

        ArrayList<produto> ListaProdutos = new ArrayList<>();
        
        //Agregando produtos:
        
        ListaProdutos.add(NovoProduto);
        ListaProdutos.add(SegundoProduto);
        ListaProdutos.add(TerceiroProduto);

        

        for(produto x: ListaProdutos){
            System.out.println(x);
        }
        
        
        //Exibindo informações sobre o produto perecível:

        System.out.println("O nome do produto perecível é:  "  + Produtoperecivel.getNomenclatura());
        System.out.println("O preço do produto perecível é: "  + Produtoperecivel.getPreco());
        System.out.println("A quantidade a ser comprada é: " + Produtoperecivel.getQuantidade());
        System.out.println("A sua data de validade em é de: " + Produtoperecivel.getDataDeValidade() + " dias.");


        
   




        
    }
}