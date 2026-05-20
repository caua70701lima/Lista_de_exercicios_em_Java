import java.util.InputMismatchException;
import java.util.Scanner;

public class IntervaloImpares {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int inicio = 0;
        int fim = 0;
        boolean valido = false;

        while (!valido) {
            try {
                System.out.println("Digite o inicio do intervalo: ");
                inicio = input.nextInt();

                System.out.println("Digite o fim do intervalo: ");
                fim = input.nextInt();

                valido = true;
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida, digite apenas numeros inteiros");
                input.nextLine();
            }
        }

        if (inicio > fim) {
            int auxiliar = inicio;
            inicio = fim;
            fim = auxiliar;
        }

        int contador = 0;
        int atual = inicio;

        while (atual <= fim) {
            if (atual % 2 != 0) {
                contador++;
            }
            atual++;
        }

        System.out.println("Total de numeros impares no intervalo: " + contador);
    }
}
