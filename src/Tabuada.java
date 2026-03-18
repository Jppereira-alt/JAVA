import java.util.Scanner;

public class Tabuada {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
          int resultado = 0;


        System.out.println("coloque o número que aparecera sua tabela: ");
        int resposta = leitura.nextInt();


        for (int i = 0; i <11 ; i++) {
            int multi= resposta * resultado;
            System.out.println(resposta + " x " + resultado++ + " = " + multi );

        }
    }
}
