public class calculadora {
    
    private int TempoTotal = 0;
    
    
    public int getTempoTotal(){
        return this.TempoTotal;
    }

    //Essa função irá receber um objeto da classe Filme!

    public void incluiFilme(Filme f){

        this.TempoTotal += f.getDuracaoEmMinutos();


    }

    //Essa função irá receber um objeto da classe Série!

    public void incluiFilme(Serie s){
        this.TempoTotal += s.getDuracaoEmMinutos();
    }

    public void incluiFilme(titulo Titulo){
        this.TempoTotal += Titulo.getDuracaoEmMinutos();


    }



}


