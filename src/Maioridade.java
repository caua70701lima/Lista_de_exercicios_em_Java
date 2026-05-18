import java.util.InputMismatchException;
import java.util.Scanner;

public class Maioridade {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int idade = 0;
        boolean valido = false;

        while (!valido) {
            try {
                System.out.println("Digite sua idade: ");
                idade = input.nextInt();
                valido = true;

            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida, você não digitou um numero");
                input.nextLine();
            }

        }


        if (idade >= 18) {
            System.out.println("Maior de idade");
        } else {
            System.out.println("Menor de idade");
        }
    }
}
