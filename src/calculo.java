import java.util.Scanner;

public class calculo {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("""
                [1] CALCULAR AREA DO QUADRADO
                [2] CALCULAR AREA DO CIRCULO""");

        double pi = 3.14;
        System.out.println("digite 1 ou 2:");

        int resposta = leitura.nextInt();

        if (resposta == 2){
            System.out.println("-----VAMOS CALCULAR A AREA DO CIRCULO-----");
            System.out.println("pi = 3,14");
            System.out.println("a formula se da por pi * raio^2, com base nisso desenvolva:");
            double raio = leitura.nextDouble();
            double resultadoRaio = Math.PI * Math.pow(raio, 2);
            int resultado2 = (int) (resultadoRaio);
            System.out.println("A AREA DO CIRCULO É "+resultado2);


        }else if (resposta == 1){
            System.out.println("-----VAMOS CALCULAR A AREA DO QUADRADO----- ");
            System.out.println("a formula se da por Lado * lado. com base nisso desenvolva:");
            int l1 = leitura.nextInt();
            System.out.println("seu primeiro lado foi "+l1);
            int l2 = leitura.nextInt();
            System.out.println("seu segundo lado foi "+ l2);
            double resultadoQuadrado = l1 * l2;
            System.out.println("A AREA DO QUADRADO É "+ resultadoQuadrado);

        }
    }
}
