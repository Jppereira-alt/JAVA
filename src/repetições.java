import java.util.Scanner;

public class repetições {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        double mediaAvaliacao = 0;
        double nota = 0;
        int totalDeNotas = 0;


        while (nota != -1) {
            System.out.println("digite a nota do filme: ");
            nota = leitura.nextDouble();

            if (nota != -1) {
                mediaAvaliacao = mediaAvaliacao + nota;
                totalDeNotas++;
            }

        }

        System.out.println("sua média sera de " + mediaAvaliacao / totalDeNotas);
        leitura.close();

    }
}
