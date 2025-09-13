import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        
        ContaTerminal conta = new ContaTerminal();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Por favor, digite o número da Conta:");
        conta.setNumero(scanner.nextInt());
        scanner.nextLine();

        System.out.println("Por favor, digite o número da Agencia:");
        conta.setAgencia(scanner.nextLine());

        System.out.println("Por favor, digite o Nome do Cliente:");
        conta.setNomeCliente(scanner.nextLine());

        System.out.println("Por favor, digite o Saldo do Cliente:");
        conta.setSaldo(scanner.nextDouble());
        scanner.nextLine();

        System.err.println("Olá " + conta.getNomeCliente() + ", obrigado por criar uma conta em nosso banco " +
                           "sua agência é " + conta.getAgencia() + ", conta " + conta.getNumero() + " e seu saldo " +
                           conta.getSaldo() + " já está disponível para saque.");
    }
}
