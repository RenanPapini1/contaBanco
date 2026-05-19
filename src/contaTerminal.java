
import java.util.Scanner;

public class contaTerminal {
    public static void main(String[] args) throws Exception {
         
        int numeroConta;
        String nomeCliente;
        String agengia;
        double saldo;

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o numero da conta: ");
        numeroConta = sc.nextInt();

        System.out.println("Digite o nome do cliente: ");
        nomeCliente = sc.next();
        System.out.println("Digite a agencia: ");
        agengia = sc.next();
        System.out.println("Digite o saldo: ");
        saldo = sc.nextDouble();

        sc.close();

        System.out.println("Olá " + nomeCliente + ", obrigado por criar uma conta em nosso banco, sua agência é " + agengia + ", conta " + numeroConta + " e seu saldo " + saldo + " já está disponível para saque.");
        







    }
}
