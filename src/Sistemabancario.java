import java.util.Scanner;

public class Sistemabancario {
    static void main(String[] args) {

        Scanner leitura = new Scanner(System.in);

        double saldo = 2500;
        double valor;

        boolean executando = true;
        while (executando) {

            System.out.println("""
                    ***********************************
                    NOME:                   João Raiol
                    IDADE:                  18 ANOS
                    SALDO BANCÁRIO:        \s""" + "R$"+saldo+"""   
                    
                    ***********************************""");

            System.out.println("""
                    [1] CONSULTAR SALDO
                    [2] SACAR VALOR
                    [3] TRANSFERIR VALOR
                    [4] SAIR""");

            System.out.println("""
                    
                    DIGITE SUA OPÇÃO DESEJADA:""");

            int resposta1 = leitura.nextInt();

            if (resposta1 == 1) {
                System.out.println("seu saldo é de: " + saldo);

            }
            if (resposta1 == 2) {
                System.out.println("Informe o valor a receber: ");
                double resposta2 = leitura.nextDouble();
                saldo = (saldo - resposta2);
                System.out.println("o saldo atual é de: " + saldo);

            }
            if (resposta1 == 3) {
                System.out.println("Informe o valor a ser transferido: ");
                double resposta3 = leitura.nextDouble();
                saldo = (saldo + resposta3);
                System.out.println("seu saldo atual é de: " + saldo);

            }
            if (resposta1 == 4) {
                System.out.println("Obrigado, Volte Sempre!");
                break;

            }
            if (resposta1 > 4) {
                System.out.println("ERRO / ESSE NÚMERO É INEXISTENTE");
                break;

            }
            if (resposta1 < 1){
                System.out.println("ERRO / ESSE NÚMERO É INEXISTENTE");
                break;
            }
        }
        leitura.close();
    }
}