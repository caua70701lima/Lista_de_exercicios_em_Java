import java.util.InputMismatchException;
import java.util.Scanner;

public class ContaBancaria {
    private String numero;
    private double saldo;

    public ContaBancaria(String numero, double saldo) {
        this.numero = numero;
        this.saldo = saldo;
    }

    public void depositar(double valor) {
        this.saldo += valor;
    }

    public void sacar(double valor) {
        if (valor <= this.saldo) {
            this.saldo -= valor;
        } else {
            System.out.println("Saldo insuficiente para realizar o saque.");
        }
    }

    public double consultarSaldo() {
        return this.saldo;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String numeroConta;
        double saldoInicial = 0;
        boolean valido = false;

        System.out.println("Digite o numero da conta: ");
        numeroConta = input.nextLine();

        while (!valido) {
            try {
                System.out.println("Digite o saldo inicial: ");
                saldoInicial = input.nextDouble();
                valido = true;
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida, digite um valor numerico.");
                input.nextLine();
            }
        }

        ContaBancaria conta = new ContaBancaria(numeroConta, saldoInicial);
        int opcao = 0;

        while (opcao != 4) {
            try {
                System.out.println("\nConta: " + conta.numero);
                System.out.println("1 - Depositar");
                System.out.println("2 - Sacar");
                System.out.println("3 - Consultar saldo");
                System.out.println("4 - Encerrar");
                System.out.println("Escolha uma opcao: ");
                opcao = input.nextInt();

                switch (opcao) {
                    case 1:
                        System.out.println("Digite o valor do deposito: ");
                        double valorDeposito = input.nextDouble();
                        conta.depositar(valorDeposito);
                        System.out.println("Deposito realizado com sucesso.");
                        break;
                    case 2:
                        System.out.println("Digite o valor do saque: ");
                        double valorSaque = input.nextDouble();
                        conta.sacar(valorSaque);
                        break;
                    case 3:
                        System.out.println("Saldo atual: " + conta.consultarSaldo());
                        break;
                    case 4:
                        System.out.println("Operacoes encerradas.");
                        break;
                    default:
                        System.out.println("Opcao invalida.");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida, digite apenas numeros.");
                input.nextLine();
            }
        }
    }
}
