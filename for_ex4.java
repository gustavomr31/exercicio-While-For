// Gustavo Muniz Ruiz
import java.util.Scanner;
public class for_ex4 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        double somaAlturas = 0.0;
        int contadorMaioresDe50 = 0;
        for (int i = 1; i <= 10; i++) {
            System.out.println("\n Pessoa " + i + " ");
            System.out.print("Digite a idade: ");
            int idade = scanner.nextInt();
            System.out.print("Digite a altura (em metros): ");
            double altura = scanner.nextDouble();
            if (idade > 50) {
                somaAlturas += altura;
                contadorMaioresDe50++;
            }
        }
        System.out.println("\nResultado ");
        if (contadorMaioresDe50 > 0) {
            double media = somaAlturas / contadorMaioresDe50;
            System.out.printf("A média das alturas das pessoas com mais de 50 anos é: %.2f metros\n", media);
        } else {
            System.out.println("Não foram encontradas pessoas com mais de 50 anos.");
        }
    }
}