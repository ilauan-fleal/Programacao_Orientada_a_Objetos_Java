

public class FiltroRecomendacao{
    
  
    public void filtra(classificavel Classificavel){
        if(Classificavel.getClassificacao() >= 4){
            System.out.println("Está entre os preferidos do momento.\n");
        }else if(Classificavel.getClassificacao() >= 2){
            System.out.println("É muito bem avaliado no momento.\n");
        }else {
            System.out.println("Favor colocar na sua lista, para assistir ao filme depois!\n");
        }


    }

}