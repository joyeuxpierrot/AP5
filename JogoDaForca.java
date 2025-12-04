package AP5;


import java.util.Arrays;
import java.util.Scanner;

public class JogoDaForca {
    int chances = 6;
    char letra;
    char[] palavrac;
    char[] letrasCertas;
    boolean acerto;
    
    
    
    Scanner scanner = new Scanner(System.in);

    //metodo para iniciar o jogo da forca
    void iniciarJogo (String palavra){
        palavrac = palavra.toCharArray();  
        letrasCertas = new char[palavrac.length];
        for (int i = 0; i < letrasCertas.length; i++){
            letrasCertas[i] = '_';
        }
        solicitarLetra();
    }

    void solicitarLetra(){//metodo que solicita letra
        
        System.out.println("\nDigite uma letra: ");
        letra = scanner.nextLine().charAt(0);
        validarLetra(letra);
    }

    void validarLetra (char letra){
        acerto = false;
        for (int i = 0; i < palavrac.length; i++ ){
            if (letra == palavrac[i] ) {
                //se a letra corresponder ao indice, então ele chama o atualizar resposta
                atualizarResposta(i);
            }
        }
            //se já tiver percorrido toda a palavra e a mesma nao tiver tido acertos,
            // ele chama o metodo de atualizar erros.
        if (acerto == false) {
            atualizarErros();
        }
        else exibirResultado();    

        
        
    }
    //atualiza o resultado e chama o método de solicitar letra
    void exibirResultado (){
        System.out.println("\n"+String.valueOf(letrasCertas));

        if (Arrays.equals(letrasCertas, palavrac)) {
            System.out.println("\nParabens, voce ganhou ^u^");
            System.exit(0);
        }
        if (acerto) { 
            System.err.println("\nVoce acertou! Ainda restam "+chances+" chances!");
            solicitarLetra();
        }
        if (acerto == false)  {
            if (chances == 0) {
                System.err.println("\nChances esgostas! Voce perdeu :/ ");
                System.exit(0);
            }
            System.err.println("\nVoce errou! Ainda restam "+chances+" chances!");
            solicitarLetra();
                
        }
            
        

    }



    void atualizarErros (){ //decrementa as chances a cada erro
        chances--;
        exibirResultado();
    }

    void atualizarResposta(int indice){
        acerto = true;
        letrasCertas[indice] = letra;
        
    }
}