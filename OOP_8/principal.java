package OOP_8;

public class principal{
    public static void main(String[] args) {
        cachorro Cachorro = new cachorro();
        gato Gato = new gato();

        Cachorro.EmitirSom();
        Gato.EmitirSom();
        
        Cachorro.AbanarCauda();
        Gato.ArranharMoveis();
    }
}

