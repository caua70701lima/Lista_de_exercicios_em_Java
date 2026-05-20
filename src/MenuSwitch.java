import java.util.InputMismatchException;
import java.util.Scanner;

public class MenuSwitch {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Consultar");
            System.out.println("3 - Atualizar");
            System.out.println("4 - Excluir");
            System.out.println("Escolha uma opcao: ");
            int opcao = input.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Acao escolhida: Cadastrar");
                    break;
                case 2:
                    System.out.println("Acao escolhida: Consultar");
                    break;
                case 3:
                    System.out.println("Acao escolhida: Atualizar");
                    break;
                case 4:
                    System.out.println("Acao escolhida: Excluir");
                    break;
                default:
                    System.out.println("Opcao invalida.");
                    break;
            }
        } catch (InputMismatchException e) {
            System.out.println("Entrada invalida, digite um numero inteiro.");
        }
    }
}
