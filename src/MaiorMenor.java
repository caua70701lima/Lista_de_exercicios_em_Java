import java.util.InputMismatchException;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class MaiorMenor {

    public static void main() {

        List<String> valores = new ArrayList<>();

        Scanner input = new Scanner(System.in);
        boolean valido = false;
        String a = "";
        for(int i = 1; i <= 5; i++){
            while (!valido) {
                try{
                    System.out.println("Digite o " + i +"° valor:");
                    a = input.nextLine();

                    valido = true;
                } catch(InputMismatchException e){
                    System.out.println("Não é um numero.");
                }
            }
            valores.add(a);
            valido = false;
        }


        System.out.println(valores);
    }
}