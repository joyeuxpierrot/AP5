package AP5;
import AP5.JogoDaForca;
public class JogoDaForcaTeste {
    public static void main(String[] args) {
        BancoDePalavras banco = new BancoDePalavras();
        JogoDaForca forca = new JogoDaForca();

        String palavra = banco.sortear();
        System.out.printf("\n"+palavra);
        forca.iniciarJogo(palavra);
        
    }
}