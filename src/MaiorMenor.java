import java.util.*;

public class MaiorMenor {

    public static void main() {

        List<Integer> valores = new ArrayList<>();

        Scanner input = new Scanner(System.in);
        boolean valido = false;
        int a = 0;
        for(int i = 1; i <= 5; i++){
            while (!valido) {
                try{
                    System.out.println("Digite o " + i +"° valor:");
                    a = input.nextInt();

                    valido = true;
                } catch(InputMismatchException e){
                    System.out.println("Não é um numero.");
                    input.nextLine();
                }
            }
            valores.add(a);
            valido = false;
        }
        // Lógica Manual de verificação
        int maior = valores.get(0);
        int menor = valores.get(0);

        for(int i: valores){
            if(i > maior){
                maior = i;
            }
            if(i < menor){
                menor = i;
            }
        }
        System.out.println("\nMaior: " + maior + " Menor: " + menor);


        // Algoritmo pronto
        int min = Collections.min(valores);
        int max = Collections.max(valores);
        System.out.println("Menor valor: " + min + " | Maior valor: " + max);
    }
}