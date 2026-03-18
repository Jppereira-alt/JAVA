import java.util.Scanner;

public class Doisnumeros {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

            System.out.println("digite numero: ");
            int resposta = leitura.nextInt();

        System.out.println("digite outro numero");
        int resposta1 = leitura.nextInt();

            if (resposta == resposta1){
                System.out.println("seus numeros sao iguais");

            }if (resposta != resposta1){
            System.out.println("seus numeros são diferentes");

            }if (resposta>resposta1){
            System.out.println("seu primeiro numero é maior que o segundo");

            }if (resposta < resposta1){
            System.out.println("o segundo numero é menor que o primeiro");

        }
    }
}
