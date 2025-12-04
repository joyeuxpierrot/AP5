package AP5;

import java.util.Random;

public class BancoDePalavras {
    String[]  palavras;

    public BancoDePalavras () {

        this.palavras = new String[] {

        "prato", "tempo", "caderno", "mesa", "futebol"

        };
    }
    String sortear(){

        String palavra = "";
        Random random = new Random();
        int indice = random.nextInt(this.palavras.length);
        return palavras [indice];

    }

}