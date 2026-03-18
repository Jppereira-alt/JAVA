import java.util.Random;
import java.util.Scanner;

public class Adivinhação {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        Random random = new Random();
        int aleatorio = random.nextInt(50) + 1;

        for (int i = 1; i <= 5; i++) {
            System.out.println("adivinhe o numero que estou pensando: ");

            int resposta = leitura.nextInt();

            if(resposta == aleatorio){
                System.out.println("voce acertou");
                System.out.println("o numero que estava pensando era o "+aleatorio);
                break;
            }

            if(resposta < aleatorio){
                System.out.println("VOCE chutou baixo, o numero é maior");

            }else if (resposta > aleatorio){
                System.out.println("voce chutou alto, o numero é menor");

            }


            //chave abaixo é do for//
        }

    }
}
