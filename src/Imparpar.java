import java.util.Scanner;

public class Imparpar {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("solicite um número: ");
        int resposta = leitura.nextInt();
        if (resposta % 2 == 0){
            System.out.println("seu numero é par");
        }else {
            System.out.println("seu numero é impar");
        }
    }
}
