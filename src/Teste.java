import java.util.Random;
import java.util.Scanner;

 class Teste {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

       int saldoAtual= 1000;
       int saldo=0;
       int transferencia=0;

        /***********************************************
         Dados iniciais do cliente:

         Nome: Matheus Nascimento Guedes
         Tipo conta: Corrente
         Saldo: R$ 1000,00
        **********************************************/

       int operacao = 0;

           while (operacao != 4) {

               System.out.println("""
                       Operações
                       
                       1.Consulte o saldo
                       2.Receber valor
                       3.Transferir valor
                       4.Sair
                       """);

               System.out.println("Digite a opção desejada:");
               operacao = leitura.nextInt();

               if (operacao < 1 || operacao > 4) {
                   System.out.println("Opção inválida! Tente novamente.");
                   continue;
               }

               if (operacao == 1) {
                   System.out.println("O saldo atual é: R$" + saldoAtual);
               }
               if (operacao == 2) {
                   System.out.println("Informe o valor a receber?");
                   saldo = leitura.nextInt();

                   saldoAtual = saldoAtual + saldo;

                   System.out.println("Saldo atual: R$" + saldoAtual);
               }

               if (operacao == 3) {
                   System.out.println("Informe o valor a transferir?");
                   transferencia = leitura.nextInt();

                   if (transferencia > saldoAtual) {
                       System.out.println("Saldo atual insuficiente!");
                   }
                   else {
                       saldoAtual = saldoAtual - transferencia;
                       System.out.println("Saldo atual: R$" + saldoAtual);
                   }
               }

           }
       }




}
