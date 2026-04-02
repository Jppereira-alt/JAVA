import java.util.Scanner;

public class Calcularoperadores {
    static void main(String[] args) {

        Scanner leitura = new Scanner(System.in);
        boolean enquanto = true;

        while (enquanto) {

            System.out.println("""
                    ****************************
                    QUAL OPERADOR VOCÊ IRÁ USAR?
                    ****************************
                    """);

            System.out.println("""
                    [1] (+) Adição
                    [2] (-) Subtração
                    [3] (*) Multiplicação
                    [4] (/) Divisão
                    [5] (**) Potência
                    [6] SAIR
                    """);
            System.out.println("DIGITE A OPÇÃO DESEJADA: ");

            int resposta = leitura.nextInt();

            if (resposta == 1) {

                System.out.println("DIGITE NÚMEROS PARA SOMAR: ");
                int resposta1 = leitura.nextInt();
                System.out.println("digite outro numero: ");
                int resposta2 = leitura.nextInt();

                int resposta3 = resposta1 + resposta2;
                System.out.println("o resultado dessa conta se dar por " + resposta3);
            }

            if (resposta == 2) {

                System.out.println("DIGITE NÚMEROS PARA SUBTRAIR: ");
                int resposta1 = leitura.nextInt();
                System.out.println("digite outro numero: ");
                int resposta2 = leitura.nextInt();

                int resposta3 = resposta1 - resposta2;
                System.out.println("o resultado dessa conta se dar por " + resposta3);

            }

            if (resposta == 3) {

                System.out.println("DIGITE NÚMEROS PARA MULTIPLICAR: ");
                int resposta1 = leitura.nextInt();
                System.out.println("digite outro numero: ");
                int resposta2 = leitura.nextInt();

                int resposta3 = resposta1 * resposta2;
                System.out.println("o resultado dessa conta se dar por " + resposta3);

            }

            if (resposta == 4) {

                System.out.println("DIGITE NÚMEROS PARA DIVIDIR: ");
                int resposta1 = leitura.nextInt();
                System.out.println("digite outro numero: ");
                int resposta2 = leitura.nextInt();

                int resposta3 = resposta1 / resposta2;
                System.out.println("o resultado dessa conta se dar por " + resposta3);

                if (resposta2 == 0){
                    System.out.println("DIVISÃO POR 0 É INVÁLIDA");
                    break;
                }
            }
            if (resposta == 5){
                System.out.println("DIGITE NÚMEROS PARA COLOCAR NA BASE: ");
                int resposta1 = leitura.nextInt();
                System.out.println("DIGITE OUTRO NUMERO PARA A POTÊNCIA: ");
                int resposta2 = leitura.nextInt();

                double resposta3= Math.pow(resposta1, resposta2);
                System.out.println("o resultado dessa conta de dar por " + resposta3);
            }
            if (resposta == 6){
                System.out.println("SAINDO...");
                break;
            }

            if (resposta >=7){
                System.out.println("ERRO, NUMERO INEXISTENTE");
                break;
            }

            System.out.println("deseja continuar? (Y/N)");
            char resposta3 = leitura.next(). charAt(0);

            if (resposta3 == 'y' || resposta3 == 'Y') {
                System.out.println("Certo então, Continue");
            }

            if (resposta3 == 'n' || resposta3 == 'N'){
                System.out.println("Saindo...");
                break;
            }
        }
    }
}