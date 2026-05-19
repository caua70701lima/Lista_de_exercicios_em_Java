import java.util.InputMismatchException;
import java.util.Scanner;

public class Fatorial {
    public static void main() {
        Scanner input = new Scanner(System.in);
        int numero = 0;
        boolean valido = false;
        int fat = 1;

        while (!valido) {

            try {
                System.out.println("Digite um numero positivo: ");
                numero = input.nextInt();

                if (numero <= 0) {
                    throw new IllegalArgumentException("Número negativo, não é permitido");
                }

                valido = true;
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida, deve ser um numero positivo");
                input.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

            while (numero > 1) {
                fat = fat * numero;
                numero = numero - 1;
            }
            System.out.println("O resultado é: " + fat);


    }
}
