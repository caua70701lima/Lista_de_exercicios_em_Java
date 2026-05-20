import java.util.InputMismatchException;
import java.util.Scanner;

public class Calculadora {

    public double somar(double a, double b) {
        return a + b;
    }
    public double subtrair(double a, double b) {
        return a - b;
    }
    public double multiplicar(double a, double b) {
        return a * b;
    }
    public double dividir(double a, double b) {
        if (b == 0) {
            System.out.println("Nao e possivel dividir por zero.");
            return 0;
        }
        return a / b;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Calculadora calculadora = new Calculadora();
        int opcao = 0;
        boolean valido = false;
        double a = 0;
        double b = 0;

        while (!valido) {
            try {
                System.out.println("1 - Somar");
                System.out.println("2 - Subtrair");
                System.out.println("3 - Multiplicar");
                System.out.println("4 - Dividir");
                System.out.println("Escolha uma opcao: ");
                opcao = input.nextInt();

                if (opcao < 1 || opcao > 4) {
                    System.out.println("Opcao invalida.");
                    return;
                }

                System.out.println("Digite o primeiro numero: ");
                a = input.nextDouble();

                System.out.println("Digite o segundo numero: ");
                b = input.nextDouble();

                valido = true;
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida, digite apenas numeros.");
                input.nextLine();
            }
        }

        switch (opcao) {
            case 1:
                System.out.println("Resultado: " + calculadora.somar(a, b));
                break;
            case 2:
                System.out.println("Resultado: " + calculadora.subtrair(a, b));
                break;
            case 3:
                System.out.println("Resultado: " + calculadora.multiplicar(a, b));
                break;
            case 4:
                System.out.println("Resultado: " + calculadora.dividir(a, b));
                break;
            default:
                System.out.println("Opcao invalida.");
                break;
        }
    }
}
