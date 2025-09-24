// Gustavo Muniz Ruiz
import java.util.Scanner;
public class ex6 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int contador = 1;
        int menor = 0;

        do {
            System.out.print("Digite o número " + contador + ": ");
            int num = scanner.nextInt();

            if (contador == 1) {
                menor = num;
            } else if (num < menor) {
                menor = num;
            }

            contador++;
        } while (contador <= 10);

        System.out.println("\nO menor número é: " + menor);


    }
}
